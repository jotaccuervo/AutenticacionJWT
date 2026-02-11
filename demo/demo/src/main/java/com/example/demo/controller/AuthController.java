package com.example.demo.controller;

import com.example.demo.model.UserCredentials;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Key;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // Clave secreta para firmar JWT (en producción, usar @Value o Vault)
    private static final String SECRET = "supersecretkeysupersecretkey123456";
    private static final long EXPIRATION_MS = 3600000; // 1 hora
    private final Key secretKey = Keys.hmacShaKeyFor(SECRET.getBytes());

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserCredentials creds) {
        // Validación simple: en producción validar contra BD
        if ("user".equals(creds.getUsername()) && "password".equals(creds.getPassword())) {

            String token = Jwts.builder()
                .setSubject(creds.getUsername())
                .claim("roles", List.of("USER")) // quitar el prefijo ROLE_
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();

            return ResponseEntity.ok(token);
        } else {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}
