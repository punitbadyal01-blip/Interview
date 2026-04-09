package com.interview.service;

import com.interview.dto.QuestionResponse;
import com.interview.entity.Question;
import com.interview.exception.ResourceNotFoundException;
import com.interview.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuestionService {
    private final QuestionRepository questionRepository;

    /**
     * Get all questions
     */
    public List<QuestionResponse> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get active questions only
     */
    public List<QuestionResponse> getActiveQuestions() {
        return questionRepository.findByActiveTrue().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get question by ID
     */
    public QuestionResponse getQuestionById(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));
        return convertToResponse(question);
    }

    /**
     * Get questions by category
     */
    public List<QuestionResponse> getQuestionsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        return questionRepository.findByCategoryAndActiveTrue(category).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get questions by difficulty
     */
    public List<QuestionResponse> getQuestionsByDifficulty(String difficulty) {
        if (difficulty == null || difficulty.trim().isEmpty()) {
            throw new IllegalArgumentException("Difficulty cannot be empty");
        }
        return questionRepository.findByDifficultyAndActiveTrue(difficulty).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get questions by category and difficulty
     */
    public List<QuestionResponse> getQuestionsByCategoryAndDifficulty(String category, String difficulty) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        if (difficulty == null || difficulty.trim().isEmpty()) {
            throw new IllegalArgumentException("Difficulty cannot be empty");
        }
        return questionRepository.findByCategoryAndDifficulty(category, difficulty).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get question with full details (for admin purposes)
     */
    public Question getQuestionFullDetails(Long questionId) {
        return questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));
    }

    /**
     * Convert Question entity to QuestionResponse DTO
     */
    private QuestionResponse convertToResponse(Question question) {
        return new QuestionResponse(
                question.getId(),
                question.getQuestionText(),
                question.getCategory(),
                question.getDifficulty(),
                question.getMaxScore(),
                question.getCreatedAt());
    }

    /**
     * Get all available categories
     */
    public List<String> getAllCategories() {
        return questionRepository.findAll().stream()
                .map(Question::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Get all difficulty levels
     */
    public List<String> getAllDifficultyLevels() {
        return questionRepository.findAll().stream()
                .map(Question::getDifficulty)
                .distinct()
                .collect(Collectors.toList());
    }
}
