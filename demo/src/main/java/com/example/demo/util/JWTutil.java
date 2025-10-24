package com.example.demo.util;

import io.jsonwebtoken.Jwts;//use to create tokens
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.util.Date;
import java.security.Key;

public class JWTutil {

    // Secret key for signing,better to keep in env file
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token validity: 1 hour
    private static final long EXPIRATION_TIME = 60 * 60 * 1000;

    public static String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)           // payload: email
                .setIssuedAt(new Date())     // issue time
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
}
