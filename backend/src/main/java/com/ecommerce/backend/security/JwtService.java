package com.ecommerce.backend.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
 private final String secretKey;
    private final long expirationTime;

    public JwtService(
            @Value("${jwt.secret}") String secretKey,
            @Value("${jwt.expiration}") long expirationTime) {

        this.secretKey = secretKey;
        this.expirationTime = expirationTime;
    }
    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    public String generateToken(String userId){
        Date now = new Date();
        return Jwts.builder()
        .subject(userId)
        .issuedAt(now)
        .expiration(new Date(now.getTime()+expirationTime))
        .signWith(getSigningKey())
        .compact();
    }
}
