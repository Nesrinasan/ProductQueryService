package com.backendguru.education.ProductQueryService.service;

import com.backendguru.education.ProductQueryService.dto.ProductUpdatedEvent;
import com.backendguru.education.ProductQueryService.model.ProductReadModel;
import com.backendguru.education.ProductQueryService.repo.ProductReadModelRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductQueryService {
    private final ProductReadModelRepository repository;
    private final ModelMapper modelMapper;

    public ProductQueryService(ProductReadModelRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    public ProductReadModel createOrUpdateProduct(ProductReadModel product) {
        // MongoDB'de save metodu, aynı ID ile çağrılırsa günceller, yoksa yaratır.
        return repository.save(product);
    }

    public void updateProduct(ProductUpdatedEvent productUpdatedEvent) {
        String productId = productUpdatedEvent.getProductId();
        Optional<ProductReadModel> byProductId = repository.findByProductId(productId);
        if(byProductId.isPresent()){
            ProductReadModel productReadModel = byProductId.get();
            productReadModel.setName(productUpdatedEvent.getName());
            repository.save(productReadModel);
        }

    }


}
