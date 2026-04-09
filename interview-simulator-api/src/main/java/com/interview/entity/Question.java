package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String questionText;

    @Column(length = 50)
    private String category; // e.g., "Java", "Spring Boot", "Database"

    @Column(length = 50)
    private String difficulty; // e.g., "Easy", "Medium", "Hard"

    @Column(columnDefinition = "LONGTEXT")
    private String expectedAnswer; // Model answer with keywords

    @Column(columnDefinition = "LONGTEXT")
    private String keywords; // Comma-separated keywords for evaluation

    @Column(nullable = false)
    private int maxScore = 100;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt = System.currentTimeMillis();
}
