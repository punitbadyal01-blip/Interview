package com.interview.repository;

import com.interview.entity.Answer;
import com.interview.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByUser(User user);

    List<Answer> findByUserId(Long userId);

    List<Answer> findByUserId(Long userId);

    long countByUserId(Long userId);

    @Query("SELECT AVG(a.score) FROM Answer a WHERE a.user.id = ?1")
    Double getAverageScoreByUserId(Long userId);

    @Query("SELECT COUNT(a) FROM Answer a WHERE a.user.id = ?1 AND a.feedback = 'Excellent'")
    long countExcellentAnswersByUserId(Long userId);

    @Query("SELECT COUNT(a) FROM Answer a WHERE a.user.id = ?1 AND a.feedback = 'Good'")
    long countGoodAnswersByUserId(Long userId);

    @Query("SELECT COUNT(a) FROM Answer a WHERE a.user.id = ?1 AND a.feedback = 'Needs Improvement'")
    long countNeedsImprovementAnswersByUserId(Long userId);
}
