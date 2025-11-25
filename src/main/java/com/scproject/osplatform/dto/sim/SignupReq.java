package com.scproject.osplatform.dto.sim;

public class SignupReq {

    private String name;            // 이름
    private String loginId;         // 아이디
    private String password;        // 비밀번호
    private String passwordConfirm; // 비밀번호 확인

    public SignupReq() {}

    public String getName() { return name; }
    public String getLoginId() { return loginId; }
    public String getPassword() { return password; }
    public String getPasswordConfirm() { return passwordConfirm; }

    public void setName(String name) { this.name = name; }
    public void setLoginId(String loginId) { this.loginId = loginId; }
    public void setPassword(String password) { this.password = password; }
    public void setPasswordConfirm(String passwordConfirm) { this.passwordConfirm = passwordConfirm; }
}
