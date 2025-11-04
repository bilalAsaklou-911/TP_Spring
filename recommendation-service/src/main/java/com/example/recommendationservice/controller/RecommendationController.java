package com.example.recommendationservice.controller;

import com.example.recommendationservice.dto.CreateRecommendationRequest;
import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.service.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    
    @Autowired
    private RecommendationService recommendationService;
    

    @PostMapping
    public ResponseEntity<Map<String, Object>> createRecommendation( 
            @Valid @RequestBody CreateRecommendationRequest newRecommendation) {
        
        try {
            
            Recommendation recommendation = new Recommendation(
                newRecommendation.getProductId(),
                newRecommendation.getAuthor(),
                newRecommendation.getRate(),
                newRecommendation.getContent()
            );
            
            
            Recommendation savedRecommendation = recommendationService.createRecommendation(recommendation);
            
           
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Recommendation created successfully");
            response.put("recommendationId", savedRecommendation.getRecommendationId());
            response.put("productId", savedRecommendation.getProductId());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();  
            errorResponse.put("error", "Failed to create recommendation: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
   
    @GetMapping
    public ResponseEntity<List<Recommendation>> getAllRecommendations() {
        List<Recommendation> recommendations = recommendationService.findAll();
        return ResponseEntity.ok(recommendations);
    }
    
   
    @GetMapping("/{id}")
    public ResponseEntity<Recommendation> getRecommendationById(@PathVariable Long id) {
        Recommendation recommendation = recommendationService.findById(id);
        if (recommendation != null) {
            return ResponseEntity.ok(recommendation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Recommendation>> getRecommendationsByProductId(@PathVariable Long productId) {
        List<Recommendation> recommendations = recommendationService.findByProductId(productId);
        
        if (recommendations.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(recommendations);
    }
    
   
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecommendation(
            @PathVariable Long id,
            @Valid @RequestBody CreateRecommendationRequest request) {
        
        try {
            
            Recommendation existingRecommendation = recommendationService.findById(id);
            if (existingRecommendation == null) {
                Map<String, Object> errorResponse = new HashMap<>(); 
                errorResponse.put("error", "Recommendation not found with id: " + id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }
            
         
            Recommendation recommendation = new Recommendation(
                id,
                request.getProductId(),
                request.getAuthor(),
                request.getRate(),
                request.getContent()
            );
            
            Recommendation updated = recommendationService.updateRecommendation(recommendation);
            
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                Map<String, Object> errorResponse = new HashMap<>();  
                errorResponse.put("error", "Failed to update recommendation");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
            }
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to update recommendation: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteRecommendation(@PathVariable Long id) {
        try {
            
            if (!recommendationService.existsById(id)) {
                Map<String, Object> errorResponse = new HashMap<>(); 
                errorResponse.put("error", "Recommendation not found with id: " + id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }
            
            recommendationService.deleteRecommendation(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Recommendation deleted successfully");
            response.put("deletedId", id);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();  
            errorResponse.put("error", "Failed to delete recommendation: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}