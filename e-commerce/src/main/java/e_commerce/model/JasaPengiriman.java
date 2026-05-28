package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "jasa_pengiriman")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JasaPengiriman {

    @Id
    @Column(name = "no_pengiriman", length = 50)
    private String noPengiriman;

    @Column(name = "kargo_pengiriman", length = 100, nullable = false)
    private String kargoPengiriman;

    @Column(name = "jasa_pengiriman", length = 100, nullable = false)
    private String jasaPengiriman;

    @Column(name = "biaya_pengiriman", precision = 12, scale = 2, nullable = false)
    private BigDecimal biayaPengiriman;

    @Column(name = "status_pengiriman", length = 50, nullable = false)
    private String statusPengiriman;
}