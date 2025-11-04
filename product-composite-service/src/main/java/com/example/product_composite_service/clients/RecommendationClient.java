package com.example.product_composite_service.clients;

import com.example.product_composite_service.model.Recommendation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@FeignClient(name = "recommendation-service")
public interface RecommendationClient {
    
    @GetMapping("/api/recommendations/product/{productId}")
    List<Recommendation> getRecommendationsByProductId(@PathVariable Long productId);
}