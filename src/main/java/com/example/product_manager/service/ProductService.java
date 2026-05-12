package com.example.product_manager.service;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.ProductEntity;
import com.example.product_manager.mapper.ProductMapper;
import com.example.product_manager.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Value("${config.pagination.get-all-products.items-per-page}")
    private int itemsPerPage;

    @Value("${config.pagination.get-all-products.start-at-first-page}")
    private Boolean startAtFirstPage;

    public List<ProductDto> getAllProducts() {
        double totalProducts = productRepository.count();
        int startPage = 0;

        if (itemsPerPage < 1) itemsPerPage = 1;
        if (Boolean.FALSE.equals(startAtFirstPage)) startPage = (int) Math.ceil(totalProducts / itemsPerPage) - 1;

        List<ProductEntity> productEntities = productRepository.findAll(PageRequest.of(startPage, itemsPerPage)).getContent();

        if (productEntities.isEmpty()) return new ArrayList<>();
        return productMapper.mapProductEntityListToDtoList(productEntities);
    }
    
    public ProductDto getProductById(Long id) {
        if (id == null) throw new IllegalArgumentException("Product id can not be null");

        Optional<ProductEntity> productEntity = productRepository.findById(id);

        if (productEntity.isEmpty()) throw new EntityNotFoundException("Product with id " + id + " not found");

        return productMapper.mapProductEntityToDto(productEntity.get());
    }

    public ProductDto createProduct(String title, String description, BigDecimal unitPrice) {
        if (title == null || description == null || unitPrice == null)
            throw new IllegalArgumentException("Title, Description and UnitPrice are required");

        ProductEntity productEntity = new ProductEntity(null, title, description, unitPrice);
        ProductEntity newProduct = productRepository.save(productEntity);

        return productMapper.mapProductEntityToDto(newProduct);
    }

    public ProductDto updateProductById(Long id, String title, String description, BigDecimal unitPrice) {
        if (id == null) throw new IllegalArgumentException("Product id can not be null");
        if (title == null && description == null && unitPrice == null)
            throw new IllegalArgumentException("Any one of Title, Description or UnitPrice are required");

        Optional<ProductEntity> oldProductEntity = productRepository.findById(id);
        if (oldProductEntity.isEmpty()) throw new EntityNotFoundException("Product with id " + id + " not found");

        ProductEntity newProductEntity = oldProductEntity.get();
        if (title != null) newProductEntity.setTitle(title);
        if (description != null) newProductEntity.setDescription(description);
        if (unitPrice != null) newProductEntity.setUnitPrice(unitPrice);

        ProductEntity updatedEntity = productRepository.save(newProductEntity);
        return productMapper.mapProductEntityToDto(updatedEntity);
    }

    public ProductDto deleteProduct(Long id) {
        if (id == null) throw new IllegalArgumentException("Product id can not be null");

        Optional<ProductEntity> productEntity = productRepository.findById(id);

        if (productEntity.isEmpty()) throw new EntityNotFoundException("Product with id " + id + " not found");

        productRepository.delete(productEntity.get());

        return productMapper.mapProductEntityToDto(productEntity.get());
    }
}
