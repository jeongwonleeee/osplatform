package com.scproject.osplatform.controller;

import com.scproject.osplatform.dto.sim.SignupReq;
import com.scproject.osplatform.entity.User;
import com.scproject.osplatform.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * ID 중복확인
     * GET /api/auth/check-id?loginId=aaa
     */
    @GetMapping("/check-id")
    public ResponseEntity<?> checkId(@RequestParam("loginId") String loginId) {

        boolean exists = userRepository.existsByLoginId(loginId);

        if (exists) {
            return ResponseEntity.ok(Map.of(
                    "available", false,
                    "message", "이미 존재하는 아이디입니다."
            ));
        } else {
            return ResponseEntity.ok(Map.of(
                    "available", true,
                    "message", "사용 가능한 아이디입니다."
            ));
        }
    }

    /**
     * 회원가입
     * POST /api/auth/signup
     * body: { "name": "...", "loginId": "...", "password": "...", "passwordConfirm": "..." }
     */
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupReq req) {

        // 비밀번호 확인 체크
        if (!req.getPassword().equals(req.getPasswordConfirm())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
        }

        // ID 중복 체크
        if (userRepository.existsByLoginId(req.getLoginId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "이미 존재하는 아이디입니다.");
        }

        // User 엔티티 생성 (email은 UI에서 안 쓰니까 일단 null)
        User user = new User();
        user.setName(req.getName());
        user.setLoginId(req.getLoginId());
        user.setPassword(req.getPassword());
        user.setEmail(null); // User 엔티티에 email 필드가 있어서 일단 null로 채워줌

        userRepository.save(user);

        return ResponseEntity.ok(Map.of(
                "ok", true,
                "message", "회원가입이 완료되었습니다."
        ));
    }

    /**
     * 로그인
     * POST /api/auth/login
     * body: { "loginId": "...", "password": "..." }
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        String loginId = req.get("loginId");
        String password = req.get("password");

        if (loginId == null || password == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "아이디와 비밀번호를 입력해주세요.");
        }

        User user = userRepository.findByLoginId(loginId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.UNAUTHORIZED, "아이디 또는 비밀번호가 올바르지 않습니다.")
                );

        if (!user.getPassword().equals(password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        // 로그인 성공 → 프론트에서 userId, loginId, name 사용 가능
        return ResponseEntity.ok(Map.of(
                "ok", true,
                "userId", user.getId(),
                "loginId", user.getLoginId(),
                "name", user.getName()
        ));
    }
}