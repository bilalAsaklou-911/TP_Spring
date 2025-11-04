package com.example.product_composite_service.clients;

import com.example.product_composite_service.model.Review;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@FeignClient(name = "review-service")
public interface ReviewClient {
    
    @GetMapping("/reviews/product/{productId}")
    List<Review> getReviewsByProductId(@PathVariable Long productId);
}