package com.scproject.osplatform.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users") // DB 테이블 이름
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;               // PK

    @Column(nullable = false, unique = true, length = 50)
    private String loginId;        // 로그인용 ID

    @Column(nullable = false, length = 100)
    private String password;       // 비밀번호 (지금은 평문, 나중에 암호화 가능)

    @Column(nullable = false, length = 50)
    private String name;           // 이름

//    @Column(nullable = true, unique = false, length = 100)
    private String email;          // 이메일

    private LocalDateTime createdAt;  // 가입일

    // === 기본 생성자 필수 ===
    public User() {
    }

    // 편한 생성자 (필요하면 사용)
    public User(String loginId, String password, String name, String email) {
        this.loginId = loginId;
        this.password = password;
        this.name = name;
        this.email = email;
        this.createdAt = LocalDateTime.now();
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    // === Getter / Setter ===

    public Long getId() {
        return id;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}