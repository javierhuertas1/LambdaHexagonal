package org.example.infrastructure.adapter.out.memory;
import org.example.domain.model.Producto;
import org.example.domain.port.ProductoRepository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ProductoRepositoryInMemory implements ProductoRepository {

    private final Map<String, Producto> almacenamiento = new ConcurrentHashMap<>();

    @Override
    public Producto guardar(Producto producto) {
        almacenamiento.put(producto.getId(), producto);
        return producto;
    }



}
