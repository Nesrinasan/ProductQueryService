package com.backendguru.education.ProductQueryService.config;

import com.backendguru.education.ProductQueryService.dto.ProductCreatedEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class KafkaConsumerConfig {

    // application.yml dosyasından değerleri alıyoruz
    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${spring.kafka.consumer.group-id}")
    private String groupId;

    // Varsayılan offset reset politikası için de değer alabiliriz
    @Value("${spring.kafka.consumer.auto-offset-reset}")
    private String autoOffsetReset;

    // 1. ConsumerFactory Bean'i: Kafka bağlantı ayarlarını ve deserializer'ları tanımlar.
    @Bean
    public ConsumerFactory<String, ProductCreatedEvent> consumerFactory() {
        Map<String, Object> props = new HashMap<>();

        // 1.1. Zorunlu Bağlantı ve Kimlik Ayarları
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, autoOffsetReset);

        // 1.2. Deserializer Ayarları: String Key ve JSON Value bekliyoruz.
        // ErrorHandlingDeserializer ile sarmalayarak, JSON formatı bozuk gelse bile uygulamanın çökmesini engelleriz.

         //Key Deserializer
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);

        // Value Deserializer
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, JsonDeserializer.class);
//
        // 1.3. Json Deserializer Özel Ayarları
        // Bu ayarlar, gelen JSON'ın hangi Java sınıfına dönüştürüleceğini belirtir.
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false); // Header kullanmadan tip bilgisi
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, ProductCreatedEvent.class.getName());



        return new DefaultKafkaConsumerFactory<>(props);
    }

    // 2. KafkaListenerContainerFactory Bean'i: @KafkaListener'ların nasıl çalışacağını belirler.
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProductCreatedEvent> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProductCreatedEvent> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);

        return factory;
    }
}