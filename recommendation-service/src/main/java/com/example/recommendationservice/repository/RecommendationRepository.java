package com.example.recommendationservice.repository;

import com.example.recommendationservice.model.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    
    
    List<Recommendation> findByProductId(Long productId);
    
    boolean existsByProductId(Long productId);
 
    void deleteByProductId(Long productId);
}