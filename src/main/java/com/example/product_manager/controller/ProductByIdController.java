package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/getProductById")
@RequiredArgsConstructor
public class ProductByIdController {
    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> product(@PathVariable long id) {
        ProductDto product = productService.getProductById(id);

        if (product == null) throw new RuntimeException();

        return ResponseEntity.ok(product);
    }
}
