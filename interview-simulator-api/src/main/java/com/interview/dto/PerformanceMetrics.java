package com.interview.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceMetrics {
    private Long userId;
    private int totalAnswers;
    private int averageScore;
    private int excellentCount;
    private int goodCount;
    private int needsImprovementCount;
}
