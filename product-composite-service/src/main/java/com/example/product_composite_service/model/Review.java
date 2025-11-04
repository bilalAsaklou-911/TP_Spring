package com.example.product_composite_service.model;

public class Review {
	private String reviewId;     
	private String productId;      
    private String author;     
    private String subject;    
    private String content;    

 
    public Review() {}

    public Review(String reviewId, String productId, String author, String subject, String content) {
        this.reviewId = reviewId;   
        this.productId = productId;
        this.author = author;
        this.subject = subject;
        this.content = content;
    }

    public String getReviewId() { return reviewId; }           
    public void setReviewId(String reviewId) { this.reviewId = reviewId; } 

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId=" + reviewId + 
                ", productId=" + productId +
                ", author='" + author + '\'' +
                ", subject='" + subject + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}