package com.ecommerce.service;

import org.jboss.aerogear.security.otp.Totp;
import org.jboss.aerogear.security.otp.api.Base32;
import org.springframework.stereotype.Service;

@Service
public class TwoFactorAuthService {

    // Generate secret key baru untuk kustomer saat mendaftar 2FA
    public String generateSecretKey() {
        return Base32.random();
    }

    // Validasi kode TOTP yang dimasukkan pengguna
    public boolean verifyCode(String secret, String code) {
        try {
            Totp totp = new Totp(secret);
            return totp.verify(code);
        } catch (Exception e) {
            return false;
        }
    }
}