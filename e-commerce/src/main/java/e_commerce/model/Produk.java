package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "produk")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produk")
    private Long idProduk;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_kategori", referencedColumnName = "id_kategori")
    private Kategori kategori;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_merek", referencedColumnName = "id_merek")
    private Merek merek;

    @Column(name = "nama", length = 255, nullable = false)
    private String nama;

    @Column(name = "gambar", length = 255)
    private String gambar;

    @Column(name = "harga", precision = 12, scale = 2, nullable = false)
    private BigDecimal harga;

    @Column(name = "stok", nullable = false)
    private Integer stok = 0;

    @Column(name = "spesifikasi", columnDefinition = "TEXT")
    private String spesifikasi;

    @Column(name = "keterangan", columnDefinition = "TEXT")
    private String keterangan;

    @Column(name = "tanggal_masuk", insertable = false, updatable = false)
    private LocalDateTime tanggalMasuk;

    @PrePersist
    protected void onCreate() {
        this.tanggalMasuk = LocalDateTime.now();
    }
}