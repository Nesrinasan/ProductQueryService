package com.backendguru.education.ProductQueryService.listener;

import com.backendguru.education.ProductQueryService.dto.ProductCreatedEvent;
import com.backendguru.education.ProductQueryService.dto.ProductUpdatedEvent;
import com.backendguru.education.ProductQueryService.exception.ProductException;
import com.backendguru.education.ProductQueryService.model.ProductReadModel;
import com.backendguru.education.ProductQueryService.service.ProductQueryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;


@Component
public class ProductUpdateEventHandler {

    private static final Logger log = LoggerFactory.getLogger(ProductUpdateEventHandler.class);

    private final ProductQueryService queryService;

    public ProductUpdateEventHandler(ProductQueryService queryService) {
        this.queryService = queryService;
    }


    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 3000, multiplier = 3),
            include = {DataAccessResourceFailureException.class}
    )
    @KafkaListener(
            topics = "product_updated_event",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleProductUpdatedEvent(ProductUpdatedEvent event, Acknowledgment acknowledgment, @Header(KafkaHeaders.RECEIVED_KEY) String key) {

        log.info("Kafka'dan ProductCreatedEvent alındı: Ürün ID={}", event.getProductId());

        try {

            updateProduct(event);
            acknowledgment.acknowledge();
        } catch (IllegalArgumentException e) {
            log.error("Ez ve Geç: Ürün fiyatı negatif.", e);
            acknowledgment.acknowledge();

        }
    }

    public void updateProduct(ProductUpdatedEvent readModel) {
        queryService.updateProduct(readModel);
    }

}