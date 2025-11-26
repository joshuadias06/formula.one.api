package com.f1picks.score.repository;

import com.f1picks.score.model.UserScore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserScoreRepository extends JpaRepository<UserScore, Long> {
    Optional<UserScore> findByEmail(String email);
}
