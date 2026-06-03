package com.attraction.session17_bai01;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MovieTicketJwtExample {

    public static void main(String[] args) {
        // (1) Create a single secret key for both signing and verification
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        // (2) Define claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", 123L);
        claims.put("roles", "USER");

        // (3) Issue time and expiration
        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600 * 1000L); // 1 hour

        // (4) Build and sign JWT
        String jwtToken = Jwts.builder()
                .setClaims(claims)
                .setSubject("user@movieticket.com")
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        System.out.println("Generated JWT: " + jwtToken);

        try {
            // (5) Verify and parse using the same key
            Jws<Claims> parsed = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(jwtToken);

            System.out.println("JWT is valid and verified!");

            Claims body = parsed.getBody();
            String subject = body.getSubject();
            Long userId = body.get("userId", Long.class);
            String roles = body.get("roles", String.class);

            System.out.println("Subject: " + subject);
            System.out.println("User ID: " + userId);
            System.out.println("Roles: " + roles);
        } catch (Exception e) {
            System.err.println("Invalid JWT: " + e.getMessage());
        }
    }
}

