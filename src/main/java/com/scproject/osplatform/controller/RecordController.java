package com.scproject.osplatform.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.scproject.osplatform.dto.sim.RecordSaveReq;
import com.scproject.osplatform.entity.Record;
import com.scproject.osplatform.entity.User;
import com.scproject.osplatform.repository.RecordRepository;
import com.scproject.osplatform.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    private final RecordRepository recordRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    public RecordController(RecordRepository recordRepository,
                            UserRepository userRepository,
                            ObjectMapper objectMapper) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * 1) 기록 저장
     *    POST /api/records/save
     *
     * 프론트에서 보내는 예시:
     * {
     *   "userId": 3,
     *   "type": "sim",
     *   "title": "CPU Scheduling (FCFS)",
     *   "payload": { ... }   // 시뮬/비교 결과 전체
     * }
     */
    @PostMapping("/save")
    public ResponseEntity<?> saveRecord(@RequestBody RecordSaveReq request) {
        try {
            if (request.getUserId() == null || request.getType() == null || request.getPayload() == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("ok", false, "message", "userId / type / payload 는 필수입니다."));
            }

            // 1) userId → User 엔티티 찾기
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() ->
                            new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

            // 2) payload Map 전체를 JSON 문자열로 변환
            String payloadJson = objectMapper.writeValueAsString(request.getPayload());

            // 3) Record 엔티티 채우기
            Record record = new Record();
            record.setUser(user);
            record.setType(request.getType());
            record.setResultJson(payloadJson);

            // 선택: payload 안에 alg1 / alg2 / input 비슷한 정보 있으면 뽑아서 넣기
            Object alg1 = request.getPayload().get("alg1");
            if (alg1 instanceof String) {
                record.setAlg1((String) alg1);
            }

            Object alg2 = request.getPayload().get("alg2");
            if (alg2 instanceof String) {
                record.setAlg2((String) alg2);
            }

            // input 은 상황에 따라 저장 방식 다르게 하고 싶으면 여기서 결정
            // 예시로 processes 나 refs 가 있으면 거기서 문자열로 뽑아 넣을 수 있음
            if (request.getPayload().containsKey("processes")) {
                record.setInput(objectMapper.writeValueAsString(request.getPayload().get("processes")));
            } else if (request.getPayload().containsKey("refs")) {
                record.setInput(objectMapper.writeValueAsString(request.getPayload().get("refs")));
            }

            // 4) 저장
            Record saved = recordRepository.save(record);

            return ResponseEntity.ok(Map.of(
                    "ok", true,
                    "id", saved.getId()
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("ok", false, "message", "기록 저장 중 오류가 발생했습니다."));
        }
    }

    /**
     * 2) 기록 목록 조회
     *    GET /api/records?userId=3
     *
     * 응답 예시:
     * [
     *   {
     *     "id": 1,
     *     "userId": 3,
     *     "type": "sim",
     *     "createdAt": "2025-11-26T01:23:45",
     *     "payload": { ... }   // resultJson 풀어준 내용
     *   },
     *   ...
     * ]
     */
    @GetMapping
    public ResponseEntity<?> listRecords(@RequestParam Long userId) {
        try {
            List<Record> records = recordRepository.findByUser_IdOrderByCreatedAtDesc(userId);

            List<Map<String, Object>> result = new ArrayList<>();

            for (Record r : records) {
                Map<String, Object> payloadMap = Collections.emptyMap();

                if (r.getResultJson() != null) {
                    payloadMap = objectMapper.readValue(
                            r.getResultJson(),
                            new TypeReference<Map<String, Object>>() {}
                    );
                }

                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", r.getId());
                item.put("userId", userId);
                item.put("type", r.getType());
                item.put("createdAt", r.getCreatedAt());
                item.put("payload", payloadMap);

                result.add(item);
            }

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "기록 조회 중 오류가 발생했습니다."));
        }
    }

    /**
     * 3) 기록 삭제
     *    DELETE /api/records/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long id) {
        Record record = recordRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));

        recordRepository.delete(record);

        return ResponseEntity.ok(Map.of(
                "ok", true,
                "deletedId", id
        ));
    }
}