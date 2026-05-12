package com.example.product_manager.controller;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.RequestBodys.CreateProductEntity;
import com.example.product_manager.entity.RequestBodys.UpdateProductEntity;
import com.example.product_manager.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for managing all product operations.
 */
@RestController
@RequiredArgsConstructor
public class ProductControllers {
    private final ProductService productService;

    /**
     * Function for getting a product by its id
     *
     * @param id - the id of the product you want to get
     * @return <ProductDto> - the product as a productDto
     * @throws RuntimeException - if there is an unknown error
     */
    @GetMapping("/getProductById/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable long id) {
        try {
            ProductDto product = productService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /**
     * Function for getting all products from the database
     *
     * @return List<ProductDto> - a list of all products in the database (after pagination)
     * @throws RuntimeException - if there is an unknown error
     */
    @GetMapping("/getAllProducts")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        try {
            List<ProductDto> products = productService.getAllProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /**
     * Function for creating a product
     *
     * @param createProductEntity - the request body containing title, description and unit price
     * @return id - the id of the created product
     * @throws RuntimeException - if there is an unknown error
     */
    @PostMapping("/createProduct")
    public ResponseEntity<Long> createProduct(@RequestBody CreateProductEntity createProductEntity) {
        try {
            ProductDto product = productService.createProduct(createProductEntity.getTitle(), createProductEntity.getDescription(), createProductEntity.getUnitPrice());
            return ResponseEntity.ok(product.getId());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /**
     * Function for updating a product by its id
     *
     * @param id                  - the id of the product you want to update
     * @param updateProductEntity - the request body containing title, description and unit price
     * @return <ProductDto> - the product as a productDto
     * @throws RuntimeException - if there is an unknown error
     */
    @PutMapping("/updateProductById/{id}")
    public ResponseEntity<ProductDto> updateProductById(@PathVariable long id, @RequestBody UpdateProductEntity updateProductEntity) {
        try {
            ProductDto productDto = productService.updateProductById(id, updateProductEntity.getTitle(), updateProductEntity.getDescription(), updateProductEntity.getUnitPrice());
            return ResponseEntity.ok(productDto);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /**
     * Function for deleting a product by its id
     *
     * @param id - the id of the product you want to delete
     * @return id - the id of the deleted product
     * @throws RuntimeException - if there is an unknown error
     */
    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<Long> deleteProduct(@PathVariable long id) {
        try {
            ProductDto product = productService.deleteProduct(id);
            return ResponseEntity.ok(product.getId());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}