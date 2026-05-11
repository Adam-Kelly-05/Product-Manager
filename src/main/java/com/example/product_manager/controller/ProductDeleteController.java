package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deleteProduct")
@RequiredArgsConstructor
public class ProductDeleteController {
    private final ProductService productService;

    @DeleteMapping("/{id}")
    public ResponseEntity<Long> product(@PathVariable long id) {
        ProductDto product = productService.deleteProduct(id);

        if (product == null) throw new RuntimeException();

        return ResponseEntity.ok(product.getId());
    }
}
