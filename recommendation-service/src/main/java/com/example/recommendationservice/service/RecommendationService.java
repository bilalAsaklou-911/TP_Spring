package com.example.recommendationservice.service;

import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecommendationService {
    
    @Autowired
    private RecommendationRepository recommendationRepository;
    

    public Recommendation createRecommendation(Recommendation recommendation) {
        return recommendationRepository.save(recommendation);
    }
    

    public List<Recommendation> findAll() {
        return recommendationRepository.findAll();
    }
    

    public Recommendation findById(Long id) {
        Optional<Recommendation> recommendation = recommendationRepository.findById(id);
        return recommendation.orElse(null);
    }
    

    public List<Recommendation> findByProductId(Long productId) {
        return recommendationRepository.findByProductId(productId);
    }
    

    public Recommendation updateRecommendation(Recommendation recommendation) {

        if (recommendation.getRecommendationId() != null && 
            recommendationRepository.existsById(recommendation.getRecommendationId())) {
            return recommendationRepository.save(recommendation);
        }
        return null; 
    }
    

    public void deleteRecommendation(Long id) {
        recommendationRepository.deleteById(id);
    }
    

    public boolean existsById(Long id) {
        return recommendationRepository.existsById(id);
    }
}