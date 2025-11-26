package com.f1picks.score.repository;

import com.f1picks.score.model.ScoreHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreHistoryRepository extends JpaRepository<ScoreHistory, Long> {
    List<ScoreHistory> findByEmailOrderByCreatedAtDesc(String email);
}
