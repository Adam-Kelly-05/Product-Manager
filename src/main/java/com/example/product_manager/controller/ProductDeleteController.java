package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for deleting products from the database.
 */
@RestController
@RequestMapping("/deleteProduct")
@RequiredArgsConstructor
public class ProductDeleteController {
    private final ProductService productService;

    /**
     * Function for deleting a product by its id
     *
     * @param id - the id of the product you want to delete
     * @return id - the id of the deleted product
     * @throws RuntimeException -if a product with that id doesn't exist
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Long> product(@PathVariable long id) {
        try {
            ProductDto product = productService.deleteProduct(id);
            return ResponseEntity.ok(product.getId());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
