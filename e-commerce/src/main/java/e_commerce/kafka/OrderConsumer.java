package com.ecommerce.kafka;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.Map;

@Service
public class OrderConsumer {

    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;
    // Inject Repository Anda di sini (OrderRepository, ProdukRepository, dll)

    public OrderConsumer(ObjectMapper objectMapper, KafkaTemplate<String, String> kafkaTemplate) {
        this.objectMapper = objectMapper;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order-placed", groupId = "ecommerce-order-group")
    @Transactional
    public void consumeOrder(String message) {
        try {
            Map<String, Object> orderData = objectMapper.readValue(message, new TypeReference<>() {
            });

            // 1. Logika bisnis: Cek stok & Kurangi Stok Produk di DB
            // 2. Simpan ke Tabel Order
            System.out.println("Memproses Invoice: " + orderData.get("no_faktur"));

            // 3. Setelah sukses, kirim trigger ke sistem logistik/pengiriman via Kafka
            Map<String, Object> shipmentData = Map.of(
                    "no_faktur", orderData.get("no_faktur"),
                    "kargo", "JNE / J&T",
                    "status_pengiriman", "PREPARING");
            kafkaTemplate.send("shipment-created", objectMapper.writeValueAsString(shipmentData));

        } catch (Exception e) {
            System.err.println("Gagal memproses order dari Kafka: " + e.getMessage());
            // Di sini bisa diimplementasikan Dead Letter Queue (DLQ) jika error berlanjut
        }
    }
}