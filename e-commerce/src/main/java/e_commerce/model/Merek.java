package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "merek")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Merek {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_merek")
    private Long idMerek;

    @Column(name = "merek", length = 100, nullable = false)
    private String merek;

    @Column(name = "gambar", length = 255)
    private String gambar;
}