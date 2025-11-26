package com.f1picks.score.controller;

import com.f1picks.score.repository.ScoreHistoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/history")
public class HistoryController {

    private final ScoreHistoryRepository historyRepo;

    public HistoryController(ScoreHistoryRepository historyRepo) {
        this.historyRepo = historyRepo;
    }

    @GetMapping
    public ResponseEntity<?> getHistory(@AuthenticationPrincipal String email) {
        return ResponseEntity.ok(historyRepo.findByEmailOrderByCreatedAtDesc(email));
    }
}

