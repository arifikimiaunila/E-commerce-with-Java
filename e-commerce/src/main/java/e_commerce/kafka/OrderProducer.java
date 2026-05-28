package com.ecommerce.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendOrderEvent(Map<String, Object> orderPayload) {
        try {
            String message = objectMapper.writeValueAsString(orderPayload);
            kafkaTemplate.send("order-placed", message);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Gagal mengonversi data order ke JSON", e);
        }
    }
}