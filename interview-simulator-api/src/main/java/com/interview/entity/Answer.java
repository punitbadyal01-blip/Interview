package com.interview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String answerText;

    @Column(nullable = false)
    private int score; // Score out of 100

    @Column(length = 50)
    private String feedback; // "Needs Improvement", "Good", "Excellent"

    @Column(columnDefinition = "LONGTEXT")
    private String detailedFeedback; // Detailed feedback message

    @Column(nullable = false)
    private int wordCount;

    @Column(nullable = false)
    private int keywordMatches; // Number of matching keywords

    @Column(name = "submitted_at", nullable = false)
    private Long submittedAt = System.currentTimeMillis();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt = System.currentTimeMillis();
}
