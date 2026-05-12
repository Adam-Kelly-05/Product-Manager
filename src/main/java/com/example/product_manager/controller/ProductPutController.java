package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * Controller for updating a product in the database.
 */
@RestController
@RequestMapping("/updateProductById")
@RequiredArgsConstructor
public class ProductPutController {
    private final ProductService productService;

    /**
     * Function for updating a product by its id
     *
     * @param id          (required) - the id of the product you want to update
     * @param title       (optional) - the title of the product you want to update
     * @param description (optional) - the description of the product you want to update
     * @param unitPrice   (optional) - the price of the product you want to update
     * @return <ProductDto> - the product as a productDto
     * @throws RuntimeException - if a product with that id doesn't exist
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProductById(@PathVariable long id, @RequestParam(required = false) String title, @RequestParam(required = false) String description, @RequestParam(required = false) BigDecimal unitPrice) {
        try {
            ProductDto productDto = productService.updateProductById(id, title, description, unitPrice);
            return ResponseEntity.ok(productDto);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
