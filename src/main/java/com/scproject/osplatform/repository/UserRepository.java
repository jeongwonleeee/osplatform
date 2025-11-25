package com.scproject.osplatform.repository;

import com.scproject.osplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // loginId 로 사용자 찾기
    Optional<User> findByLoginId(String loginId);

    boolean existsByLoginId(String loginId);
}
