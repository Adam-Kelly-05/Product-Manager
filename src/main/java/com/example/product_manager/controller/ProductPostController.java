package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.RequestBodys.CreateProductEntity;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for creating a products for the database.
 */
@RestController
@RequestMapping("/createProduct")
@RequiredArgsConstructor
public class ProductPostController {
    private final ProductService productService;

    /**
     * Function for creating a product
     *
     * @param createProductEntity - the request body containing title, description and unit price
     * @return id - the id of the created product
     * @throws RuntimeException - if there is an unknown error
     */
    @PostMapping
    public ResponseEntity<Long> postProduct(@RequestBody CreateProductEntity createProductEntity) {
        try {
            ProductDto product = productService.createProduct(createProductEntity.getTitle(), createProductEntity.getDescription(), createProductEntity.getUnitPrice());
            return ResponseEntity.ok(product.getId());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
