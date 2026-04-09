package com.interview.service;

import com.interview.dto.AnswerResponse;
import com.interview.dto.AnswerSubmissionRequest;
import com.interview.dto.PerformanceMetrics;
import com.interview.entity.Answer;
import com.interview.entity.Question;
import com.interview.entity.User;
import com.interview.exception.ResourceNotFoundException;
import com.interview.repository.AnswerRepository;
import com.interview.repository.QuestionRepository;
import com.interview.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AnswerService {
    private final AnswerRepository answerRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;

    private static final int MIN_WORD_COUNT_FOR_EXCELLENT = 100;
    private static final int MIN_WORD_COUNT_FOR_GOOD = 50;

    /**
     * Submit an answer and evaluate it
     */
    public AnswerResponse submitAnswer(AnswerSubmissionRequest request) {
        // Validate input
        if (request.getUserId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }
        if (request.getQuestionId() == null) {
            throw new IllegalArgumentException("Question ID is required");
        }
        if (request.getAnswerText() == null || request.getAnswerText().trim().isEmpty()) {
            throw new IllegalArgumentException("Answer text cannot be empty");
        }

        // Fetch user and question
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Question not found with id: " + request.getQuestionId()));

        // Evaluate the answer
        String answerText = request.getAnswerText();
        int wordCount = countWords(answerText);
        int keywordMatches = countKeywordMatches(answerText, question.getKeywords());
        int score = calculateScore(wordCount, keywordMatches, question.getMaxScore());
        String feedback = generateFeedback(score);
        String detailedFeedback = generateDetailedFeedback(score, wordCount, keywordMatches);

        // Create and save answer
        Answer answer = new Answer();
        answer.setUser(user);
        answer.setQuestion(question);
        answer.setAnswerText(answerText);
        answer.setScore(score);
        answer.setFeedback(feedback);
        answer.setDetailedFeedback(detailedFeedback);
        answer.setWordCount(wordCount);
        answer.setKeywordMatches(keywordMatches);
        answer.setSubmittedAt(System.currentTimeMillis());

        Answer savedAnswer = answerRepository.save(answer);
        return convertToResponse(savedAnswer);
    }

    /**
     * Get all answers by user
     */
    public List<AnswerResponse> getAnswersByUserId(Long userId) {
        // Verify user exists
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        return answerRepository.findByUserId(userId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get answer by ID
     */
    public AnswerResponse getAnswerById(Long answerId) {
        Answer answer = answerRepository.findById(answerId)
                .orElseThrow(() -> new ResourceNotFoundException("Answer not found with id: " + answerId));
        return convertToResponse(answer);
    }

    /**
     * Get performance metrics for a user
     */
    public PerformanceMetrics getPerformanceMetrics(Long userId) {
        // Verify user exists
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        PerformanceMetrics metrics = new PerformanceMetrics();
        metrics.setUserId(userId);
        metrics.setTotalAnswers((int) answerRepository.countByUserId(userId));

        Double avgScore = answerRepository.getAverageScoreByUserId(userId);
        metrics.setAverageScore(avgScore != null ? avgScore.intValue() : 0);

        metrics.setExcellentCount((int) answerRepository.countExcellentAnswersByUserId(userId));
        metrics.setGoodCount((int) answerRepository.countGoodAnswersByUserId(userId));
        metrics.setNeedsImprovementCount((int) answerRepository.countNeedsImprovementAnswersByUserId(userId));

        return metrics;
    }

    /**
     * Count words in the answer text
     */
    private int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        return text.trim().split("\\s+").length;
    }

    /**
     * Count matching keywords in the answer
     */
    private int countKeywordMatches(String answerText, String keywords) {
        if (keywords == null || keywords.trim().isEmpty()) {
            return 0;
        }

        String[] keywordArray = keywords.split(",");
        String answerLower = answerText.toLowerCase();
        int matches = 0;

        for (String keyword : keywordArray) {
            String keywordTrimmed = keyword.trim().toLowerCase();
            if (!keywordTrimmed.isEmpty() && answerLower.contains(keywordTrimmed)) {
                matches++;
            }
        }

        return matches;
    }

    /**
     * Calculate score based on word count and keyword matches
     */
    private int calculateScore(int wordCount, int keywordMatches, int maxScore) {
        int score = 0;

        // 60% based on keyword matches
        score += (keywordMatches * 60) / 10; // Assuming 10 keywords max

        // 40% based on word count
        if (wordCount >= MIN_WORD_COUNT_FOR_EXCELLENT) {
            score += 40;
        } else if (wordCount >= MIN_WORD_COUNT_FOR_GOOD) {
            score += 30;
        } else if (wordCount >= 20) {
            score += 20;
        } else if (wordCount >= 10) {
            score += 10;
        }

        // Normalize to maxScore
        return Math.min(score, maxScore);
    }

    /**
     * Generate feedback based on score
     */
    private String generateFeedback(int score) {
        if (score >= 80) {
            return "Excellent";
        } else if (score >= 60) {
            return "Good";
        } else {
            return "Needs Improvement";
        }
    }

    /**
     * Generate detailed feedback message
     */
    private String generateDetailedFeedback(int score, int wordCount, int keywordMatches) {
        StringBuilder feedback = new StringBuilder();

        if (score >= 80) {
            feedback.append("Excellent answer! You have demonstrated a strong understanding of the topic. ");
        } else if (score >= 60) {
            feedback.append("Good answer! You have covered the main points. ");
        } else {
            feedback.append("Your answer needs improvement. ");
        }

        feedback.append(String.format("Word count: %d. ", wordCount));
        feedback.append(String.format("Keywords matched: %d. ", keywordMatches));

        if (wordCount < MIN_WORD_COUNT_FOR_GOOD) {
            feedback.append("Consider providing a more detailed explanation. ");
        }
        if (keywordMatches < 3) {
            feedback.append("Try to include more relevant keywords in your answer. ");
        }

        return feedback.toString();
    }

    /**
     * Convert Answer entity to AnswerResponse DTO
     */
    private AnswerResponse convertToResponse(Answer answer) {
        return new AnswerResponse(
                answer.getId(),
                answer.getUser().getId(),
                answer.getQuestion().getId(),
                answer.getAnswerText(),
                answer.getScore(),
                answer.getFeedback(),
                answer.getDetailedFeedback(),
                answer.getWordCount(),
                answer.getKeywordMatches(),
                answer.getSubmittedAt());
    }
}
