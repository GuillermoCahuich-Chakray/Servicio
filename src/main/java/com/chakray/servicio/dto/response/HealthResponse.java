package com.chakray.servicio.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public class HealthResponse {

    private String estatus;
    private String servicio;
    private LocalDateTime timestamp;
    private Map<String, String> detalles;

    public HealthResponse(String estatus, String servicio, Map<String, String> detalles) {
        this.estatus = estatus;
        this.servicio = servicio;
        this.detalles = detalles;
        this.timestamp = LocalDateTime.now();
    }
    public String getEstatus() { return estatus; }
    public String getServicio() { return servicio; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Map<String, String> getDetalles() { return detalles; }
}
