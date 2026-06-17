package com.taskforge.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET = "mySuperSecretKeyForTaskForgeApplication123456789";

    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateAccessToken(
            Long userId,
            String email,
                    String role) {

            return Jwts.builder()
                            .subject(email)
                            .claim("userId", userId)
                            .claim("role", role)
                            .issuedAt(new Date())
                            .expiration(
                                            new Date(
                                                            System.currentTimeMillis()
                                                                            + 1000 * 60 * 15))
                            .signWith(key)
                            .compact();
    }
    
    public String extractEmail(String token) {

            return Jwts.parser()
                            .verifyWith(key)
                            .build()
                            .parseSignedClaims(token)
                            .getPayload()
                            .getSubject();
    }

    public boolean validateToken(String token) {

            try {

                    Jwts.parser()
                                    .verifyWith(key)
                                    .build()
                                    .parseSignedClaims(token);

                    return true;

            } catch (Exception ex) {

                    return false;
            }
    }
}