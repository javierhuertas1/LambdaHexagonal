package org.example.domain.port;

import org.example.domain.model.Producto;

public interface ProductoRepository {

    Producto guardar(Producto producto);

}
