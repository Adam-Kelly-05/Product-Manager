package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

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
     * @param title       - the title of the product you want to make
     * @param description - the description of the product you want to make
     * @param unitPrice   - the price of the product you want to make
     * @return id - the id of the created product
     */
    @PostMapping
    public ResponseEntity<Long> postProduct(String title, String description, BigDecimal unitPrice) {
        try {
            ProductDto product = productService.createProduct(title, description, unitPrice);
            return ResponseEntity.ok(product.getId());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
