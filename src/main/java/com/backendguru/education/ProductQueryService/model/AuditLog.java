package com.backendguru.education.ProductQueryService.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "auditLog")
public class AuditLog {

    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
