package com.scproject.osplatform.dto.sim;

import java.util.Map;

/**
 * 시뮬레이터 / 비교하기 페이지에서 기록 저장할 때
 * POST /api/records/save 로 보내는 JSON을 받기 위한 DTO
 *
 * 예시 요청 JSON:
 * {
 *   "userId": 3,
 *   "type": "sim",           // sim / compare / learn
 *   "title": "CPU Scheduling (FCFS)",
 *   "payload": { ... }       // 시뮬 or compare 결과 전체
 * }
 */
public class RecordSaveReq {

    private Long userId;                 // 어떤 사용자의 기록인지
    private String type;                 // sim / compare / learn
    private String title;                // 기록 제목 (엔티티에는 없지만 받아둠)
    private Map<String, Object> payload; // 결과 전체를 담은 객체

    public RecordSaveReq() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }
}