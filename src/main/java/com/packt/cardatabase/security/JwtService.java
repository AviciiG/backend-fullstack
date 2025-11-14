package com.packt.cardatabase.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    private Key key() {
        // секрет должен быть >= 32 байт для HS256
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(UserDetails user) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        return Jwts.builder()
                .setSubject(user.getUsername())      // setSubject — корректно для 0.11.x
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isValid(String token, UserDetails user) {
        String u = extractUsername(token);
        Date exp = extractAllClaims(token).getExpiration();
        return u != null && u.equals(user.getUsername()) && exp.after(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()                  // parserBuilder — верно
                .setSigningKey(key())                // setSigningKey — верно
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
