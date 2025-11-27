package com.backendguru.education.ProductQueryService.service;

import com.backendguru.education.ProductQueryService.model.AuditLog;
import com.backendguru.education.ProductQueryService.repo.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logProductCreation( String productName) {
        AuditLog log = new AuditLog();
        log.setMessage(productName + ": ürün işleme başladı");
        auditLogRepository.save(log);

    }
}
