package com.backendguru.education.ProductQueryService.repo;
import com.backendguru.education.ProductQueryService.model.ProductReadModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ProductReadModelRepository extends MongoRepository<ProductReadModel, String> {

        Optional<ProductReadModel> findByProductId(String productId);
}