package com.detector.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ScanResultRepository {

    private final JdbcTemplate jdbcTemplate;

    public ScanResultRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(String text, String flags, int score, double confidence, boolean clean) {
        String sql = "INSERT INTO scan_results (text_content, flags, score, confidence, clean) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, text, flags, score, confidence, clean);
    }
}