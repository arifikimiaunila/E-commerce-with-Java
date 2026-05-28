package com.ecommerce.controller;

import com.ecommerce.model.Kustomer;
import com.ecommerce.repository.KustomerRepository;
import com.ecommerce.service.TwoFactorAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final KustomerRepository kustomerRepository;
    private final TwoFactorAuthService tfaService;

    public AuthController(KustomerRepository kustomerRepository, TwoFactorAuthService tfaService) {
        this.kustomerRepository = kustomerRepository;
        this.tfaService = tfaService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String identifier = request.get("identifier"); // Bisa berupa Email atau Phone
        String password = request.get("password"); // Pada produksi, gunakan password encoder

        // Cari berdasarkan Email ATAU Phone (Unik)
        Optional<Kustomer> kustomerOpt = kustomerRepository.findByEmailOrPhone(identifier, identifier);

        if (kustomerOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Kredensial salah.");
        }

        Kustomer kustomer = kustomerOpt.get();

        // Cek jika 2FA aktif
        if (kustomer.isTwoFaEnabled()) {
            return ResponseEntity.ok(Map.of(
                    "status", "2FA_REQUIRED",
                    "message", "Silakan masukkan kode 2FA Anda",
                    "id_konsumen", kustomer.getIdKonsumen()));
        }

        return ResponseEntity.ok(Map.of("status", "SUCCESS", "message", "Login Berhasil"));
    }

    @PostMapping("/login/2fa")
    public ResponseEntity<?> verify2FA(@RequestBody Map<String, String> request) {
        Long idKonsumen = Long.parseLong(request.get("id_konsumen"));
        String code = request.get("code");

        Kustomer kustomer = kustomerRepository.findById(idKonsumen)
                .orElseThrow(() -> new RuntimeException("Kustomer tidak ditemukan"));

        boolean isValid = tfaService.verifyCode(kustomer.getTwoFaSecret(), code);
        if (isValid) {
            return ResponseEntity.ok(Map.of("status", "SUCCESS", "token", "JWT_TOKEN_GENERATED_HERE"));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Kode 2FA tidak valid.");
    }
}