package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.RequestBodys.UpdateProductEntity;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
     * @param id                  - the id of the product you want to update
     * @param updateProductEntity - the request body containing title, description and unit price
     * @return <ProductDto> - the product as a productDto
     * @throws RuntimeException - if there is an unknown error
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProductById(@PathVariable long id, @RequestBody UpdateProductEntity updateProductEntity) {
        try {
            ProductDto productDto = productService.updateProductById(id, updateProductEntity.getTitle(), updateProductEntity.getDescription(), updateProductEntity.getUnitPrice());
            return ResponseEntity.ok(productDto);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
