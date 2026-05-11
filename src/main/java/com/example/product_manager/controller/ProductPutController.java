package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/updateProductById")
@RequiredArgsConstructor
public class ProductPutController {
    private final ProductService productService;

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProductById(@PathVariable long id, @RequestParam(required = false) String title, @RequestParam(required = false) String description, @RequestParam(required = false) BigDecimal unitPrice) {
        ProductDto productDto = productService.updateProductById(id, title, description, unitPrice);

        return ResponseEntity.ok(productDto);
    }
}
