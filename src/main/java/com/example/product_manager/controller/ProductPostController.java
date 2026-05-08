package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/createProduct")
@RequiredArgsConstructor
public class ProductPostController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Long> postProduct(@RequestParam String title, String description, BigDecimal unitPrice) {
        ProductDto product = productService.createProduct(title, description, unitPrice);

        if (product == null) throw new RuntimeException();

        return ResponseEntity.ok(product.getId());
    }
}
