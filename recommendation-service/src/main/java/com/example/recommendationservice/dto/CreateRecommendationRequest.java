package com.example.recommendationservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateRecommendationRequest {
    
    @NotNull(message = "Product ID is mandatory")
    private Long productId;
    
    private String author;
    
    @Min(value = 0, message = "La note ne peut pas être inférieure à 0")
    @Max(value = 100, message = "La note ne peut pas dépasser 100")
    private int rate;
    
    private String content;
    
 
    public CreateRecommendationRequest() {}
    
  
    public CreateRecommendationRequest(Long productId, String author, int rate, String content) {
        this.productId = productId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }
    
 
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}