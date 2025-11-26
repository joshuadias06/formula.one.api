package com.f1picks.score.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_score")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private int totalScore = 0;
    private int level = 1;
    private int coins = 0;

    private LocalDateTime lastUpdate = LocalDateTime.now();
}
