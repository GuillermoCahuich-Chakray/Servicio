package com.chakray.servicio.controller;

import com.chakray.servicio.dto.response.HealthResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/health")
@Tag(name = "Health", description = "Endpoint para verificar el estado del servicio")
public class HealthController {

    @Autowired
    private DataSource dataSource;

    @Operation(summary = "Verificar estado del servicio")
    @GetMapping
    public ResponseEntity<HealthResponse> health() {
        Map<String, String> details = new HashMap<>();
        details.put("BD", checkDatabase() ? "Disponible" : "No disponible");
        details.put("Servicios", checkExternalService() ? "Disponible" : "No disponible");

        HealthResponse healthResponse = new HealthResponse(
            "Disponible", 
            "Servicio de Usuarios", 
            details);

        return ResponseEntity.ok(healthResponse);
    }

    // Métodos de simulación
    private boolean checkDatabase() {
        try (Connection conn = dataSource.getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    private boolean checkExternalService() {
        // Simula un servicio externo
        return true;
    }

}
