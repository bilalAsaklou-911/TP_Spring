package com.example.product_composite_service.model;

public class Recommendation {
	private String recommendationId;  
	private String productId;         
    private String author;          
    private int rate;          
    private String content;         

    
    public Recommendation() {}
    
    
    public Recommendation(String recommendationId, String productId, String author, Integer rate, String content) {
        this.recommendationId = recommendationId;
        this.productId = productId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }

    
    public String getRecommendationId() { return recommendationId; }
    public void setRecommendationId(String recommendationId) { this.recommendationId = recommendationId; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getRate() { return rate; }           
    public void setRate(Integer rate) { this.rate = rate; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}