package com.interview.controller;

import com.interview.dto.AnswerSubmissionRequest;
import com.interview.dto.AnswerResponse;
import com.interview.dto.PerformanceMetrics;
import com.interview.service.AnswerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/answers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class AnswerController {
    private final AnswerService answerService;

    /**
     * Submit an answer
     * POST /api/v1/answers/submit
     */
    @PostMapping("/submit")
    public ResponseEntity<?> submitAnswer(@Valid @RequestBody AnswerSubmissionRequest request) {
        try {
            AnswerResponse answerResponse = answerService.submitAnswer(request);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Answer submitted successfully");
            response.put("answer", answerResponse);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Get all answers by user
     * GET /api/v1/answers/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAnswersByUserId(@PathVariable Long userId) {
        try {
            List<AnswerResponse> answers = answerService.getAnswersByUserId(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("answers", answers);
            response.put("count", answers.size());
            response.put("userId", userId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * Get answer by ID
     * GET /api/v1/answers/{answerId}
     */
    @GetMapping("/{answerId}")
    public ResponseEntity<?> getAnswerById(@PathVariable Long answerId) {
        try {
            AnswerResponse answerResponse = answerService.getAnswerById(answerId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("answer", answerResponse);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * Get performance metrics for a user
     * GET /api/v1/answers/performance/{userId}
     */
    @GetMapping("/performance/{userId}")
    public ResponseEntity<?> getPerformanceMetrics(@PathVariable Long userId) {
        try {
            PerformanceMetrics metrics = answerService.getPerformanceMetrics(userId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("metrics", metrics);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
