package org.example.infrastructure.adapter.in.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import org.example.application.dto.CrearProductoRequest;
import org.example.application.dto.CrearProductoResponse;
import org.example.application.usercase.CrearProductoUseCase;
import org.example.infrastructure.config.DependenciasFactory;

public class CrearProductoLambda implements RequestHandler<CrearProductoRequest, CrearProductoResponse> {

    private final CrearProductoUseCase useCase;

    public CrearProductoLambda() {
        this.useCase = new DependenciasFactory().crearCrearProductoUseCase();
    }

    @Override
    public CrearProductoResponse handleRequest(CrearProductoRequest input, Context context) {
        return useCase.ejecutar(input);
    }
}
