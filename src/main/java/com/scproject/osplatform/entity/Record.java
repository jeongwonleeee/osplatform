package com.scproject.osplatform.entity;

import jakarta.persistence.*;              // JPA 어노테이션들
import java.time.LocalDateTime;            // 날짜/시간

@Entity
@Table(name = "records")
public class Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 기존 User 엔티티랑 연결 (User 엔티티 패키지가 같다고 가정)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // sim / compare / learn
    private String type;

    private String alg1;
    private String alg2;

    @Lob
    private String input;          // 입력값

    @Lob
    @Column(name = "result_json")
    private String resultJson;     // 결과 JSON 통째로

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // === 생성 시 자동으로 시간 넣기 ===
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // === 기본 생성자 필수 ===
    public Record() {
    }

    // === getter / setter ===

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}