package org.example.domain.model;
import java.math.BigDecimal;

public class Producto {


    private String id;
    private String nombre;
    private BigDecimal precio;

    public Producto(String id, String nombre, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }

    public void setId(String id) { this.id = id; }



}
