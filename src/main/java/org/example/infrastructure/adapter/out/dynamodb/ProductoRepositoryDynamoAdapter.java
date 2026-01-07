package org.example.infrastructure.adapter.out.dynamodb;
import org.example.domain.model.Producto;
import org.example.domain.port.ProductoRepository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;

import java.util.HashMap;
import java.util.Map;



public class ProductoRepositoryDynamoAdapter implements ProductoRepository {

    private final DynamoDbClient dynamoDbClient;
    private final String nombreTabla;


    public ProductoRepositoryDynamoAdapter(DynamoDbClient dynamoDbClient, String nombreTabla) {
        this.dynamoDbClient = dynamoDbClient;
        this.nombreTabla = nombreTabla;
    }


    @Override
    public Producto guardar(Producto producto) {
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("id", AttributeValue.builder().s(producto.getId()).build());
        item.put("nombre", AttributeValue.builder().s(producto.getNombre()).build());
        item.put("precio", AttributeValue.builder().n(producto.getPrecio().toPlainString()).build());

        PutItemRequest request = PutItemRequest.builder()
                .tableName(nombreTabla)
                .item(item)
                .build();

        dynamoDbClient.putItem(request);
        return producto;    }


}
