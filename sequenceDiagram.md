# REST API Sequence Diagram

## Product Manager API Operations

```mermaid
sequenceDiagram
    actor Client
    participant API as ProductControllers
    participant Service as ProductService
    participant DB as Database
    participant Advice as RestControllerAdviceHandler

    Note over Client,Advice: GET /getProductById/{id}
    Client->>API: GET /getProductById/{id}
    alt Product exists
        API->>Service: getProductById(id)
        Service->>DB: Query product
        DB-->>Service: Return ProductDto
        Service-->>API: ProductDto
        API-->>Client: 200 OK - ProductDto
    else Product not found
        API->>Service: getProductById(id)
        Service->>DB: Query product
        DB-->>Service: EntityNotFoundException
        Service-->>API: EntityNotFoundException
        API->>Advice: handleEntityNotFound()
        Advice-->>Client: 404 Not Found - Error message
    else Unexpected error
        API->>Service: getProductById(id)
        Service-->>API: RuntimeException
        API->>Advice: handleRuntimeException()
        Advice-->>Client: 500 Internal Server Error - Error message
    end

    Note over Client,Advice: GET /getAllProducts
    Client->>API: GET /getAllProducts
    alt Products retrieved successfully
        API->>Service: getAllProducts()
        Service->>DB: Query all products
        DB-->>Service: List<ProductDto>
        Service-->>API: List<ProductDto>
        API-->>Client: 200 OK - List of ProductDto
    else Unexpected error
        API->>Service: getAllProducts()
        Service-->>API: RuntimeException
        API->>Advice: handleRuntimeException()
        Advice-->>Client: 500 Internal Server Error - Error message
    end

    Note over Client,Advice: POST /createProduct
    Client->>API: POST /createProduct {title, description, unitPrice}
    alt Valid input
        API->>Service: createProduct(title, description, unitPrice)
        Service->>DB: Insert new product
        DB-->>Service: ProductDto (with generated ID)
        Service-->>API: ProductDto
        API-->>Client: 200 OK - Product ID
    else Invalid input
        API->>Service: createProduct(title, description, unitPrice)
        Service-->>API: IllegalArgumentException
        API->>Advice: handleIllegalArgument()
        Advice-->>Client: 400 Bad Request - Error message
    else Unexpected error
        API->>Service: createProduct(title, description, unitPrice)
        Service-->>API: RuntimeException
        API->>Advice: handleRuntimeException()
        Advice-->>Client: 500 Internal Server Error - Error message
    end

    Note over Client,Advice: PUT /updateProductById/{id}
    Client->>API: PUT /updateProductById/{id} {title, description, unitPrice}
    alt Product exists and valid input
        API->>Service: updateProductById(id, title, description, unitPrice)
        Service->>DB: Update product
        DB-->>Service: Updated ProductDto
        Service-->>API: ProductDto
        API-->>Client: 200 OK - ProductDto
    else Product not found
        API->>Service: updateProductById(id, title, description, unitPrice)
        Service->>DB: Query product
        DB-->>Service: EntityNotFoundException
        Service-->>API: EntityNotFoundException
        API->>Advice: handleEntityNotFound()
        Advice-->>Client: 404 Not Found - Error message
    else Invalid input
        API->>Service: updateProductById(id, title, description, unitPrice)
        Service-->>API: IllegalArgumentException
        API->>Advice: handleIllegalArgument()
        Advice-->>Client: 400 Bad Request - Error message
    else Unexpected error
        API->>Service: updateProductById(id, title, description, unitPrice)
        Service-->>API: RuntimeException
        API->>Advice: handleRuntimeException()
        Advice-->>Client: 500 Internal Server Error - Error message
    end

    Note over Client,Advice: DELETE /deleteProduct/{id}
    Client->>API: DELETE /deleteProduct/{id}
    alt Product exists
        API->>Service: deleteProduct(id)
        Service->>DB: Delete product
        DB-->>Service: ProductDto
        Service-->>API: ProductDto
        API-->>Client: 200 OK - Product ID
    else Product not found
        API->>Service: deleteProduct(id)
        Service->>DB: Query product
        DB-->>Service: NoSuchElementException
        Service-->>API: NoSuchElementException
        API->>Advice: handleNoSuchElement()
        Advice-->>Client: 404 Not Found - Error message
    else Unexpected error
        API->>Service: deleteProduct(id)
        Service-->>API: RuntimeException
        API->>Advice: handleRuntimeException()
        Advice-->>Client: 500 Internal Server Error - Error message
    end
```

## API Summary

| Endpoint | Method | Purpose | Success | Error Scenarios |
|----------|--------|---------|---------|-----------------|
| `/getProductById/{id}` | GET | Retrieve product by ID | 200 - ProductDto | 404 - Not Found, 500 - Internal Error |
| `/getAllProducts` | GET | Retrieve all products | 200 - List<ProductDto> | 500 - Internal Error |
| `/createProduct` | POST | Create new product | 200 - Product ID | 400 - Bad Request, 500 - Internal Error |
| `/updateProductById/{id}` | PUT | Update product by ID | 200 - ProductDto | 400 - Bad Request, 404 - Not Found, 500 - Internal Error |
| `/deleteProduct/{id}` | DELETE | Delete product by ID | 200 - Product ID | 404 - Not Found, 500 - Internal Error |

## Exception Handling

- **400 Bad Request**: Triggered by `IllegalArgumentException` for invalid input validation
- **404 Not Found**: Triggered by `EntityNotFoundException` or `NoSuchElementException` when product doesn't exist
- **500 Internal Server Error**: Triggered by `RuntimeException` for unexpected errors