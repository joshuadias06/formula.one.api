package com.f1picks.score.service;

import com.f1picks.score.model.ScoreHistory;
import com.f1picks.score.model.UserScore;
import com.f1picks.score.repository.ScoreHistoryRepository;
import com.f1picks.score.repository.UserScoreRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ScoreService {

    private final UserScoreRepository scoreRepo;
    private final ScoreHistoryRepository historyRepo;

    public ScoreService(UserScoreRepository scoreRepo, ScoreHistoryRepository historyRepo) {
        this.scoreRepo = scoreRepo;
        this.historyRepo = historyRepo;
    }

    public UserScore getScore(String email) {
        return scoreRepo.findByEmail(email)
                .orElseGet(() -> createInitialScore(email));
    }


    public UserScore addPoints(String email, int amount, String actionType, String description) {
        UserScore score = getScore(email);

        score.setTotalScore(score.getTotalScore() + amount);
        score.setLevel(calculateLevel(score.getTotalScore()));
        score.setCoins(score.getCoins() + (amount / 10));
        score.setLastUpdate(LocalDateTime.now());

        scoreRepo.save(score);

        ScoreHistory history = new ScoreHistory();
        history.setEmail(email);
        history.setAmount(amount);
        history.setActionType(actionType);
        history.setDescription(description);

        historyRepo.save(history);

        return score;
    }

    private int calculateLevel(int score) {
        return (int) Math.sqrt(score / 100) + 1;
    }

    private UserScore createInitialScore(String email) {
        UserScore us = new UserScore();
        us.setEmail(email);
        return scoreRepo.save(us);
    }
}
