package com.scproject.osplatform.dto.sim;

public class RecordSaveReq {

    private Long userId;       // 어떤 사용자의 기록인지
    private String type;       // sim / compare / learn
    private String alg1;
    private String alg2;
    private String input;      // 시뮬레이터 입력값
    private String resultJson; // 결과 JSON 문자열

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

    public String getAlg1() {
        return alg1;
    }

    public void setAlg1(String alg1) {
        this.alg1 = alg1;
    }

    public String getAlg2() {
        return alg2;
    }

    public void setAlg2(String alg2) {
        this.alg2 = alg2;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getResultJson() {
        return resultJson;
    }

    public void setResultJson(String resultJson) {
        this.resultJson = resultJson;
    }
}