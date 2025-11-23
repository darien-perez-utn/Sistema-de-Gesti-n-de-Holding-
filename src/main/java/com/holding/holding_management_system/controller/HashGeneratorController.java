package com.holding.holding_management_system.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HashGeneratorController {

    @GetMapping("/generate-hashes")
    public String generateHashes() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String adminHash = encoder.encode("admin");
        String vendedorHash = encoder.encode("vendedor");
        String asesorHash = encoder.encode("asesor");

        return "<h1>Hashes Generados - Copiar y ejecutar en MySQL</h1>" +
                "<pre>" +
                "USE cable_vision_holding;\n" +
                "SET SQL_SAFE_UPDATES = 0;\n" +
                "TRUNCATE TABLE usuario;\n\n" +
                "-- Admin (usuario: admin, password: admin)\n" +
                "INSERT INTO usuario (username, password, rol) VALUES ('admin', '" + adminHash + "', 'ADMIN');\n\n" +
                "-- Vendedor (usuario: vendedor, password: vendedor)\n" +
                "INSERT INTO usuario (username, password, rol) VALUES ('vendedor', '" + vendedorHash
                + "', 'VENDEDOR');\n\n" +
                "-- Asesor (usuario: asesor, password: asesor)\n" +
                "INSERT INTO usuario (username, password, rol) VALUES ('asesor', '" + asesorHash + "', 'ASESOR');\n\n" +
                "SET SQL_SAFE_UPDATES = 1;\n" +
                "SELECT * FROM usuario;" +
                "</pre>";
    }
}
