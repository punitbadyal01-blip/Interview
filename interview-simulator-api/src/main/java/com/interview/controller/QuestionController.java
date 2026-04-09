package com.interview.controller;

import com.interview.dto.QuestionResponse;
import com.interview.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class QuestionController {
    private final QuestionService questionService;

    /**
     * Get all questions
     * GET /api/v1/questions
     */
    @GetMapping
    public ResponseEntity<?> getAllQuestions() {
        try {
            List<QuestionResponse> questions = questionService.getAllQuestions();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("questions", questions);
            response.put("count", questions.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Get active questions
     * GET /api/v1/questions/active
     */
    @GetMapping("/active")
    public ResponseEntity<?> getActiveQuestions() {
        try {
            List<QuestionResponse> questions = questionService.getActiveQuestions();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("questions", questions);
            response.put("count", questions.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Get question by ID
     * GET /api/v1/questions/{questionId}
     */
    @GetMapping("/{questionId}")
    public ResponseEntity<?> getQuestionById(@PathVariable Long questionId) {
        try {
            QuestionResponse question = questionService.getQuestionById(questionId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("question", question);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * Get questions by category
     * GET /api/v1/questions/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getQuestionsByCategory(@PathVariable String category) {
        try {
            List<QuestionResponse> questions = questionService.getQuestionsByCategory(category);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("questions", questions);
            response.put("count", questions.size());
            response.put("category", category);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Get questions by difficulty
     * GET /api/v1/questions/difficulty/{difficulty}
     */
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<?> getQuestionsByDifficulty(@PathVariable String difficulty) {
        try {
            List<QuestionResponse> questions = questionService.getQuestionsByDifficulty(difficulty);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("questions", questions);
            response.put("count", questions.size());
            response.put("difficulty", difficulty);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Get questions by category and difficulty
     * GET /api/v1/questions/filter?category={category}&difficulty={difficulty}
     */
    @GetMapping("/filter")
    public ResponseEntity<?> getQuestionsByFilter(
            @RequestParam String category,
            @RequestParam String difficulty) {
        try {
            List<QuestionResponse> questions = questionService.getQuestionsByCategoryAndDifficulty(category,
                    difficulty);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("questions", questions);
            response.put("count", questions.size());
            response.put("filter", Map.of("category", category, "difficulty", difficulty));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Get all categories
     * GET /api/v1/questions/categories/list
     */
    @GetMapping("/categories/list")
    public ResponseEntity<?> getAllCategories() {
        try {
            List<String> categories = questionService.getAllCategories();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("categories", categories);
            response.put("count", categories.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Get all difficulty levels
     * GET /api/v1/questions/difficulties/list
     */
    @GetMapping("/difficulties/list")
    public ResponseEntity<?> getAllDifficultyLevels() {
        try {
            List<String> difficulties = questionService.getAllDifficultyLevels();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("difficulties", difficulties);
            response.put("count", difficulties.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
