package com.example.product_composite_service.controllers;

import com.example.product_composite_service.clients.ProductClient;
import com.example.product_composite_service.clients.ReviewClient;
import com.example.product_composite_service.clients.RecommendationClient;
import com.example.product_composite_service.model.Product;
import com.example.product_composite_service.model.ProductCompositeResponse;
import com.example.product_composite_service.model.Review;
import com.example.product_composite_service.model.Recommendation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/product-composite")
public class ProductCompositeController {

    @Autowired 
    private CircuitBreakerFactory circuitBreakerFactory;
    
    @Autowired 
    private ProductClient productClient;
    
    @Autowired 
    private ReviewClient reviewClient;
    
    @Autowired 
    private RecommendationClient recommendationClient;

    
    @GetMapping("/{productId}")
    public ProductCompositeResponse getProductComposite(@PathVariable Long productId) {
        CircuitBreaker productCircuitBreaker = circuitBreakerFactory.create("productService");
        CircuitBreaker reviewCircuitBreaker = circuitBreakerFactory.create("reviewService");
        CircuitBreaker recommendationCircuitBreaker = circuitBreakerFactory.create("recommendationService");

        
        Product product = productCircuitBreaker.run(
            () -> productClient.getProductById(productId),
            throwable -> productFallback(productId, throwable)
        );

        List<Review> reviews = reviewCircuitBreaker.run(
            () -> reviewClient.getReviewsByProductId(productId),
            throwable -> reviewFallback(productId, throwable)
        );

        List<Recommendation> recommendations = recommendationCircuitBreaker.run(
            () -> recommendationClient.getRecommendationsByProductId(productId),
            throwable -> recommendationFallback(productId, throwable)
        );

        return new ProductCompositeResponse(product, reviews, recommendations);
    }

    
    private Product productFallback(Long productId, Throwable throwable) {
        System.out.println("🚨 Product Service Fallback attivato per productId: " + productId);
        return new Product(productId, "Product Temporaneamente Non Disponibile", 0.0);
    }

    private List<Review> reviewFallback(Long productId, Throwable throwable) {
        System.out.println("🚨 Review Service Fallback attivato per productId: " + productId);
        return Collections.emptyList();
    }

    private List<Recommendation> recommendationFallback(Long productId, Throwable throwable) {
        System.out.println("🚨 Recommendation Service Fallback attivato per productId: " + productId);
        return Collections.emptyList();
    }

    
    @PostMapping
    public String createProduct(@RequestBody CreateProductRequest request) {
        
        return "✅ Product created (ADMIN only): " + request.getName() + " - Weight: " + request.getWeight();
    }

    
    @PostMapping("/{productId}/reviews")
    public String addReview(@PathVariable Long productId, @RequestBody CreateReviewRequest request) {
        return "✅ Review added (ADMIN only) for product: " + productId + " - Author: " + request.getAuthor();
    }

    
    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        return "✅ Product deleted (ADMIN only): " + productId;
    }

    
    public static class CreateProductRequest {
        private String name;
        private Double weight;
        
        
        public CreateProductRequest() {}
        
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Double getWeight() { return weight; }
        public void setWeight(Double weight) { this.weight = weight; }
    }

    public static class CreateReviewRequest {
        private String author;
        private String subject;
        private String content;
        
       
        public CreateReviewRequest() {}
        
        
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }
}