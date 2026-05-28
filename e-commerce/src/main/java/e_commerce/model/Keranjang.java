package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "keranjang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Keranjang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "no_faktur", length = 50, nullable = false)
    private String noFaktur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_produk", referencedColumnName = "id_produk")
    private Produk produk;

    @Column(name = "jumlah", nullable = false)
    private Integer jumlah;

    @Column(name = "subtotal", precision = 12, scale = 2, nullable = false)
    private BigDecimal subtotal;
}