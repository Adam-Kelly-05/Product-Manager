package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for getting a product from the database.
 */
@RestController
@RequestMapping("/getProductById")
@RequiredArgsConstructor
public class ProductGetByIdController {
    private final ProductService productService;

    /**
     * Function for getting a product by its id
     *
     * @param id - the id of the product you want to get
     * @return <ProductDto> - the product as a productDto
     * @throws RuntimeException - if a product with that id doesn't exist
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> product(@PathVariable long id) {
        try {
            ProductDto product = productService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
