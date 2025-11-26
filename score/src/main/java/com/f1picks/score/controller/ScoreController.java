package com.f1picks.score.controller;

import com.f1picks.score.service.ScoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/score")
public class ScoreController {

    private final ScoreService scoreService;

    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @GetMapping
    public ResponseEntity<?> getScore(@AuthenticationPrincipal String email) {
        return ResponseEntity.ok(scoreService.getScore(email));
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@AuthenticationPrincipal String email, @RequestBody Map<String, Object> body) {
        int amount = (int) body.get("amount");
        String actionType = (String) body.get("actionType");
        String description = (String) body.get("description");

        return ResponseEntity.ok(
                scoreService.addPoints(email, amount, actionType, description)
        );
    }
}
