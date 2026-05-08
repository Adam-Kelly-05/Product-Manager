package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/getAllProducts")
@RequiredArgsConstructor
public class ProductGetAllController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDto>> product() {
        List<ProductDto> products = productService.getAllProducts();

        if (products.isEmpty()) throw new RuntimeException();

        return ResponseEntity.ok(products);
    }
}
