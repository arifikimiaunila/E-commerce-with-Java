package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "kustomer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Kustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_konsumen")
    private Long idKonsumen;

    @Column(name = "nama", length = 150, nullable = false)
    private String nama;

    @Column(name = "alamat", columnDefinition = "TEXT")
    private String alamat;

    @Column(name = "provinsi", length = 100)
    private String provinsi;

    @Column(name = "kota", length = 100)
    private String kota;

    @Column(name = "kode_pos", length = 10)
    private String kodePos;

    @Column(name = "phone", length = 20, unique = true, nullable = false)
    private String phone;

    @Column(name = "email", length = 150, unique = true, nullable = false)
    private String email;

    @Column(name = "two_fa_secret", length = 100)
    private String twoFaSecret;

    @Column(name = "two_fa_enabled")
    private Boolean twoFaEnabled = false;

    @Column(name = "nama_bank", length = 100)
    private String namaBank;

    @Column(name = "cabang", length = 100)
    private String cabang;

    @Column(name = "atas_nama", length = 150)
    private String atasNama;

    @Column(name = "rekening", length = 50)
    private String rekening;
}