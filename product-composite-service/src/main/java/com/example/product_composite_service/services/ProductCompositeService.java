package com.example.product_composite_service.services;

import com.example.product_composite_service.clients.ProductClient;
import com.example.product_composite_service.clients.ReviewClient;
import com.example.product_composite_service.clients.RecommendationClient;
import com.example.product_composite_service.model.Product;
import com.example.product_composite_service.model.ProductCompositeResponse;
import com.example.product_composite_service.model.Review;
import com.example.product_composite_service.model.Recommendation;

import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductCompositeService {

    private final CircuitBreakerFactory circuitBreakerFactory;
    private final ProductClient productClient;
    private final ReviewClient reviewClient;
    private final RecommendationClient recommendationClient;

    public ProductCompositeService(CircuitBreakerFactory circuitBreakerFactory,
                                   ProductClient productClient,
                                   ReviewClient reviewClient,
                                   RecommendationClient recommendationClient) {
        this.circuitBreakerFactory = circuitBreakerFactory;
        this.productClient = productClient;
        this.reviewClient = reviewClient;
        this.recommendationClient = recommendationClient;
    }

    public ProductCompositeResponse getProductComposite(Long productId) {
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
        System.out.println("Errore: " + throwable.getMessage());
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
}