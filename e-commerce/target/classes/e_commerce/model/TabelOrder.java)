package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tabel_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TabelOrder {

    @Id
    @Column(name = "no_faktur", length = 50)
    private String noFaktur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_konsumen", referencedColumnName = "id_konsumen")
    private Kustomer kustomer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_produk", referencedColumnName = "id_produk")
    private Produk produk;

    @Column(name = "jumlah", nullable = false)
    private Integer jumlah;

    @Column(name = "subtotal", precision = 12, scale = 2, nullable = false)
    private BigDecimal subtotal;

    @Column(name = "tanggal", insertable = false, updatable = false)
    private LocalDateTime tanggal;

    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @PrePersist
    protected void onCreate() {
        this.tanggal = LocalDateTime.now();
    }
}