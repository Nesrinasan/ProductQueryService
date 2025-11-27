
package com.backendguru.education.ProductQueryService.repo;


import com.backendguru.education.ProductQueryService.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLog, Long> {


}
