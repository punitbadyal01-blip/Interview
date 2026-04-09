package com.interview.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerResponse {
    private Long id;
    private Long userId;
    private Long questionId;
    private String answerText;
    private int score;
    private String feedback;
    private String detailedFeedback;
    private int wordCount;
    private int keywordMatches;
    private Long submittedAt;
}
