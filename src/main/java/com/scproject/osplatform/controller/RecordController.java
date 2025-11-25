package com.scproject.osplatform.controller;

import com.scproject.osplatform.dto.sim.RecordSaveReq;
import com.scproject.osplatform.entity.Record;
import com.scproject.osplatform.entity.User;
import com.scproject.osplatform.repository.RecordRepository;
import com.scproject.osplatform.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    private final RecordRepository recordRepository;
    private final UserRepository userRepository;

    // 생성자 주입
    public RecordController(RecordRepository recordRepository,
                            UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
    }

    /**
     * 기록 저장: 프론트에서 Save Result 눌렀을 때 호출
     * POST /api/records/save
     */
    @PostMapping("/save")
    public ResponseEntity<?> saveRecord(@RequestBody RecordSaveReq request) {

        // 1) userId로 User 엔티티 찾기
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // 2) Record 엔티티 생성 & 값 채우기
        Record record = new Record();
        record.setUser(user);
        record.setType(request.getType());
        record.setAlg1(request.getAlg1());
        record.setAlg2(request.getAlg2());
        record.setInput(request.getInput());
        record.setResultJson(request.getResultJson());

        // createdAt은 @PrePersist에서 자동으로 들어감

        // 3) 저장
        Record saved = recordRepository.save(record);

        // 4) 간단한 응답 리턴
        return ResponseEntity.ok(
                Map.of("ok", true,
                        "id", saved.getId())
        );
    }

    /**
     * 기록 목록 조회
     * GET /api/records?userId=1
     */
    @GetMapping
    public ResponseEntity<?> getRecordsByUser(@RequestParam("userId") Long userId) {

        // 유저 존재 여부 체크
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        // 해당 유저의 기록 최신순 조회
        var records = recordRepository.findByUser_IdOrderByCreatedAtDesc(userId);

        // 프론트에서 필요한 정보만 넘김
        var dtoList = records.stream().map(r -> Map.of(
                "id", r.getId(),
                "type", r.getType(),
                "alg1", r.getAlg1(),
                "alg2", r.getAlg2(),
                "input", r.getInput(),
                "createdAt", r.getCreatedAt()
        )).toList();

        return ResponseEntity.ok(dtoList);
    }

    /**
     * 기록 삭제
     * DELETE /api/records/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRecord(@PathVariable("id") Long id) {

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

