package com.example.recommendationservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "recommendations")
public class Recommendation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recommendationId;
    
    @Column(name = "product_id")
    private Long productId;
    
    private String author;
    
    @Min(value = 0, message = "La note ne peut pas être inférieure à 0")
    @Max(value = 100, message = "La note ne peut pas dépasser 100")
    private int rate;
    
    private String content;
    
   
    public Recommendation() {}
    
    
    public Recommendation(Long productId, String author, int rate, String content) {
        this.productId = productId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }
    
    
    public Recommendation(Long recommendationId, Long productId, String author, int rate, String content) {
        this.recommendationId = recommendationId;
        this.productId = productId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }
    
   
    public Long getRecommendationId() { return recommendationId; }
    public void setRecommendationId(Long recommendationId) { this.recommendationId = recommendationId; }
    
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public int getRate() { return rate; }
    public void setRate(int rate) { this.rate = rate; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    @Override
    public String toString() {
        return "Recommendation{" +
                "recommendationId=" + recommendationId +
                ", productId=" + productId +
                ", author='" + author + '\'' +
                ", rate=" + rate +
                ", content='" + content + '\'' +
                '}';
    }
}