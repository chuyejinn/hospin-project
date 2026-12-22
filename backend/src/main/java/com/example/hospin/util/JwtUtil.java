package com.example.hospin.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // JWT 유효기간: 24시간
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    private final Key key;

    // ✅ 키는 환경변수 JWT_SECRET에서 읽음 (HS512라서 64바이트 이상)
    public JwtUtil(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // 토큰 생성
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    // 이메일 추출
    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }

    // 역할(role) 추출
    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    // JWT Claims 파싱
    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}