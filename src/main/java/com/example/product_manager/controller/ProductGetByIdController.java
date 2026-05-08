package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/getProductById")
@RequiredArgsConstructor
public class ProductGetByIdController {
    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> product(@PathVariable long id) {
        ProductDto product = productService.getProductById(id);

        if (product == null) throw new RuntimeException();

        return ResponseEntity.ok(product);
    }
}
