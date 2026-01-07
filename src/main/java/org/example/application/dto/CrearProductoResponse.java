package org.example.application.dto;
import java.math.BigDecimal;

public class CrearProductoResponse {
    private String id;
    private String nombre;
    private BigDecimal precio;

    public CrearProductoResponse(String id, String nombre, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }
}
