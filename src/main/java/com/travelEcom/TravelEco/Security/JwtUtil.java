package com.travelEcom.TravelEco.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // GET SECRET FROM application.properties
    @Value("${jwt.secret}")
    private String secret;

    // CREATE SIGNING KEY
    private Key getSignKey() {

        return  Keys.hmacShaKeyFor(
                secret.getBytes());
    }

    // GENERATE JWT TOKEN
    public String generateToken(
            String email) {

        return Jwts.builder()

                .setSubject(email)

                .setIssuedAt(
                        new Date())

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60 * 10
                        ))

                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
    }

    // EXTRACT EMAIL FROM TOKEN
    public String extractEmail(
            String token) {

        return extractAllClaims(token)
                .getSubject();
    }

    // VALIDATE TOKEN
    public boolean validateToken(
            String token) {

        try {

            extractAllClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    // EXTRACT ALL CLAIMS
    private Claims extractAllClaims(
            String token) {

        return Jwts.parserBuilder()

                .setSigningKey(
                        getSignKey())

                .build()

                .parseClaimsJws(token)

                .getBody();
    }
}
