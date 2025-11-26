package com.f1picks.score.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "score_history")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ScoreHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private int amount;

    private String actionType;

    private String description;

    private LocalDateTime createdAt = LocalDateTime.now();
}
