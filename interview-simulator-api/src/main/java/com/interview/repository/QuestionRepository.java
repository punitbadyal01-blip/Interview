package com.interview.repository;

import com.interview.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCategory(String category);

    List<Question> findByDifficulty(String difficulty);

    List<Question> findByCategoryAndDifficulty(String category, String difficulty);

    List<Question> findByActiveTrue();

    List<Question> findByCategoryAndActiveTrue(String category);

    List<Question> findByDifficultyAndActiveTrue(String difficulty);
}
