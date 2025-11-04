package com.example.product_composite_service.model;

public class Product {
    private Long productId;
    private String name;
    private Double weight;

    // Constructeurs
    public Product() {}

    public Product(Long productId, String name, Double weight) {
        this.productId = productId;
        this.name = name;
        this.weight = weight;
    }

    // Getters & Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                '}';
    }
}