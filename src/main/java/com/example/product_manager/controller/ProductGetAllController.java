package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for getting all products from the database.
 */
@RestController
@RequestMapping("/getAllProducts")
@RequiredArgsConstructor
public class ProductGetAllController {
    private final ProductService productService;

    /**
     * Function for getting all products from the database
     *
     * @return List<ProductDto> - a list of all products in the database (after pagination)
     * @throws RuntimeException - if there is an unknown error
     */
    @GetMapping
    public ResponseEntity<List<ProductDto>> product() {
        try {
            List<ProductDto> products = productService.getAllProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
