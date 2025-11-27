package com.backendguru.education.ProductQueryService.dto;
import java.time.Instant;
public class ProductCreatedEvent {
    private String name;
    private String description;
    private Float price;
    private Instant createdAt;
    private String category;

    private String productId;

    // --- Getter ve Setter Metotları (Zorunlu) ---
    // Spring Kafka'nın JSON Deserializer'ı için zorunludur.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    // Tüm argümanlı constructor (Testler ve Üretim için faydalı)
    public ProductCreatedEvent( String name, String description, Float price, int stockQuantity, Instant createdAt, String category, String productId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.createdAt = createdAt;
        this.category = category;
        this.productId = productId;
    }
}
