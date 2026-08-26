package com.ecommerce.backend.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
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
    public String generateToken(String email){
        Date now = new Date();
        return Jwts.builder()
        .subject(email)
        .issuedAt(now)
        .expiration(new Date(now.getTime()+expirationTime))
        .signWith(getSigningKey())
        .compact();
    }
    public Claims getClaims(String token){
        return Jwts.parser().verifyWith(getSigningKey()).build()
        .parseSignedClaims(token).getPayload();
    }
    
    public String extractEmail(String token){
        return getClaims(token).getSubject();
    }
}
