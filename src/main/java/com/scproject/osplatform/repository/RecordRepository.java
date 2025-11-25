package com.scproject.osplatform.repository;

import com.scproject.osplatform.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {

    // user_id 기준으로 기록 목록 조회
    List<Record> findByUser_IdOrderByCreatedAtDesc(Long userId);
}