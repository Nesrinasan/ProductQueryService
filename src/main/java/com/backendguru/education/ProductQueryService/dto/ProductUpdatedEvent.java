package com.backendguru.education.ProductQueryService.dto;
import java.time.Instant;

public class ProductUpdatedEvent {
    private String productId;
    private String name;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
