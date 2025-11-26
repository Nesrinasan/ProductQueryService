package com.backendguru.education.ProductQueryService.listener;

import com.backendguru.education.ProductQueryService.dto.ProductCreatedEvent;
import com.backendguru.education.ProductQueryService.exception.ProductException;
import com.backendguru.education.ProductQueryService.model.ProductReadModel;
import com.backendguru.education.ProductQueryService.service.ProductQueryService;
import com.mongodb.MongoCommandException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;


@Component
public class ProductEventHandler {

    private static final Logger log = LoggerFactory.getLogger(ProductEventHandler.class);

    private final ProductQueryService queryService;

    public ProductEventHandler(ProductQueryService queryService) {
        this.queryService = queryService;
    }

    @KafkaListener(
            topics = "product_created_event",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleProductCreatedEvent(ProductCreatedEvent event, Acknowledgment acknowledgment) {

        log.info("Kafka'dan ProductCreatedEvent alındı: Ürün ID={}", event.getId());

        ProductReadModel readModel = new ProductReadModel(
                event.getId(),
                event.getName(),
                event.getDescription(),
                event.getPrice()
        );

        try {
            createQuery(readModel);
            log.info("Ürün Read Model (MongoDB) başarıyla güncellendi: {}", readModel.getId());
            acknowledgment.acknowledge();
        }catch (IllegalArgumentException e) {
            log.error("Ez ve Geç: Ürün fiyatı negatif.", e);
            acknowledgment.acknowledge();

        }  catch (Exception e) {
            log.error("Beklenmedik bir hata oluştu.", e);
            throw new RuntimeException(e);
        }
    }

    public void createQuery(ProductReadModel readModel) {
        validationModel(readModel);
        queryService.createOrUpdateProduct(readModel);
    }

    private void validationModel(ProductReadModel readModel) {
        if (readModel.getPrice() < 0) {
            throw new IllegalArgumentException("Ürün fiyatı negatif olamaz.");
        }

        if (readModel.getCategory().equals("Elektronik")) {
            throw new ProductException("Elektronik categorysinde ürün update'i bu kanaldan yapılamaz");

        }
    }
}