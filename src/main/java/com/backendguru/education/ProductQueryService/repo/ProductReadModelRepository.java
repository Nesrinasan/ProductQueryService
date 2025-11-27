package com.backendguru.education.ProductQueryService.repo;
import com.backendguru.education.ProductQueryService.model.ProductReadModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductReadModelRepository extends MongoRepository<ProductReadModel, String> {

        ProductReadModel findByProductId(String productId);
}