package com.example.product_manager.service;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.ProductEntity;
import com.example.product_manager.mapper.ProductMapper;
import com.example.product_manager.repository.ProductRepository;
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

        if (startAtFirstPage == false) startPage = (int) Math.ceil(totalProducts / itemsPerPage) - 1;

        List<ProductEntity> productEntities = productRepository.findAll(PageRequest.of(startPage, itemsPerPage)).getContent();

        if (productEntities.isEmpty()) return new ArrayList<>();

        return productMapper.mapProductEntityListToDtoList(productEntities);
    }

    public ProductDto getProductById(Long id) {
        if (id == null) return null;

        Optional<ProductEntity> productEntity = productRepository.findById(id);

        if (productEntity.isEmpty()) return null;

        return productMapper.mapProductEntityToDto(productEntity.get());
    }

    public ProductDto createProduct(String title, String description, BigDecimal unitPrice) {
        if (title == null || description == null || unitPrice == null) return null;

        ProductEntity productEntity = new ProductEntity(null, title, description, unitPrice);
        productRepository.save(productEntity);

        return productMapper.mapProductEntityToDto(productEntity);
    }

    public ProductDto updateProductById(Long id, String title, String description, BigDecimal unitPrice) {
        Optional<ProductEntity> oldProductEntity = productRepository.findById(id);
        if (oldProductEntity.isEmpty()) return null;

        ProductEntity newProductEntity = oldProductEntity.get();
        if (title != null) newProductEntity.setTitle(title);
        if (description != null) newProductEntity.setDescription(description);
        if (unitPrice != null) newProductEntity.setUnitPrice(unitPrice);

        productRepository.save(newProductEntity);

        return productMapper.mapProductEntityToDto(newProductEntity);
    }

    public ProductDto deleteProduct(Long id) {
        if (id == null) return null;

        Optional<ProductEntity> productEntity = productRepository.findById(id);

        if (productEntity.isEmpty()) return null;

        productRepository.delete(productEntity.get());

        return productMapper.mapProductEntityToDto(productEntity.get());
    }
}
