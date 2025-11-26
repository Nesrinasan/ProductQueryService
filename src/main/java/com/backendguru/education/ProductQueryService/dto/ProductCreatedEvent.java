package com.backendguru.education.ProductQueryService.dto;
import java.time.Instant;
public class ProductCreatedEvent {
    private String id;
    private String name;
    private String description;
    private Float price;
    private Instant createdAt;

    // --- Getter ve Setter Metotları (Zorunlu) ---
    // Spring Kafka'nın JSON Deserializer'ı için zorunludur.

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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


    // Diğer tüm alanlar için de Getter/Setter metotları eklenmelidir.
    // ...

    // Default Constructor (JSON Deserialization için zorunlu)
    public ProductCreatedEvent() {}

    // Tüm argümanlı constructor (Testler ve Üretim için faydalı)
    public ProductCreatedEvent(String id, String name, String description, Float price, int stockQuantity, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.createdAt = createdAt;
    }
}
