package com.ecommerce.controller;

import com.ecommerce.kafka.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody Map<String, Object> payload) {
        // Generate No Faktur secara otomatis dan unik
        String noFaktur = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        payload.put("no_faktur", noFaktur);

        // Kirim data transaksi ke Kafka secara asinkron
        orderProducer.sendOrderEvent(payload);

        return ResponseEntity.accepted().body(Map.of(
                "message", "Order Anda sedang diproses",
                "no_faktur", noFaktur));
    }
}