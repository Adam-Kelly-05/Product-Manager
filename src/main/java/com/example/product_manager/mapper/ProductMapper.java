package com.example.product_manager.mapper;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.ProductEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapper {
    public ProductDto mapProductEntityToDto(ProductEntity productEntity) {
        return ProductDto.builder()
                .id(productEntity.getId())
                .title(productEntity.getTitle())
                .description(productEntity.getDescription())
                .unitPrice(productEntity.getUnitPrice())
                .build();
    }

    public List<ProductDto> mapProductEntityListToDtoList(List<ProductEntity> productEntities) {
        List<ProductDto> productDtos = new ArrayList<>();
        for (ProductEntity currentProductEntity : productEntities) {
            productDtos.add(ProductDto.builder()
                    .id(currentProductEntity.getId())
                    .title(currentProductEntity.getTitle())
                    .description(currentProductEntity.getDescription())
                    .unitPrice(currentProductEntity.getUnitPrice())
                    .build());
        }
        return productDtos;
    }
}