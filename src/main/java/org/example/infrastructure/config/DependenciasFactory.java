package org.example.infrastructure.config;


import org.example.application.usercase.CrearProductoUseCase;
import org.example.domain.port.ProductoRepository;
import org.example.infrastructure.adapter.out.dynamodb.ProductoRepositoryDynamoAdapter;
import org.example.infrastructure.adapter.out.memory.ProductoRepositoryInMemory;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

public class DependenciasFactory {

    public CrearProductoUseCase crearCrearProductoUseCase() {
        String tabla = System.getenv("TABLA_PRODUCTOS");
        if (tabla == null || tabla.isBlank()) {
            throw new IllegalStateException("Falta la variable de entorno TABLA_PRODUCTOS");
        }

        DynamoDbClient dynamoDbClient = DynamoDbClient.create();
        ProductoRepository repo = new ProductoRepositoryDynamoAdapter(dynamoDbClient, tabla);

        return new CrearProductoUseCase(repo);
    }
}
