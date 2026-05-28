package com.ecommerce.repository;

import com.ecommerce.model.Kustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface KustomerRepository extends JpaRepository<Kustomer, Long> {

    // Query untuk login fleksibel (bisa menggunakan Email ATAU No Handphone)
    Optional<Kustomer> findByEmailOrPhone(String email, String phone);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
}