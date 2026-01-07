package org.example.application.usercase;
import org.example.application.dto.CrearProductoRequest;
import org.example.application.dto.CrearProductoResponse;
import org.example.domain.model.Producto;
import org.example.domain.port.ProductoRepository;

import java.util.UUID;

public class CrearProductoUseCase {

    private final ProductoRepository productoRepository;
    public CrearProductoUseCase(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public CrearProductoResponse ejecutar(CrearProductoRequest request) {
        if (request == null || request.getNombre() == null || request.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (request.getPrecio() == null) {
            throw new IllegalArgumentException("El precio es obligatorio");
        }

        Producto producto = new Producto(null, request.getNombre(), request.getPrecio());
        producto.setId(UUID.randomUUID().toString());

        Producto guardado = productoRepository.guardar(producto);

        return new CrearProductoResponse(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getPrecio()
        );
    }

}
