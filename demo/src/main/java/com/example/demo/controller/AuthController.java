package com.example.demo.controller;

import com.example.demo.dto.Login;
import com.example.demo.dto.Signup;
import com.example.demo.util.JWTutil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    // ✅ LOGIN API (already done)
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Login request) {
        if (request.getEmail() == null || request.getEmail().isEmpty() ||
                request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new RuntimeException("Email and password are required!");
        }

        String token = JWTutil.generateToken(request.getEmail());
        Map<String, String> response = new HashMap<>();
        response.put("email", request.getEmail());
        response.put("token", token);
        return response;
    }

    // 🆕 SIGNUP API
    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody Signup request) {

        Map<String, Object> response = new HashMap<>();

        // Validate required fields
        if (request.getEmail() == null || request.getEmail().isEmpty() ||
                request.getPassword() == null || request.getPassword().isEmpty()) {

            response.put("success", false);
            response.put("message", "Email and password are required!");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);//201
        }

        // Simulate token generation
        String token = JWTutil.generateToken(request.getEmail());

        // Return wrapped response
        response.put("success", true);
        response.put("message", "Signup successful!");
        response.put("token", token);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
