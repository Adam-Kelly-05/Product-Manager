package com.example.product_manager;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.ProductEntity;
import com.example.product_manager.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductManagerMapperTests {
    private static final ProductEntity ENTITY = new ProductEntity(1L, "Laptop", "Gaming Laptop", new BigDecimal("999.99"));
    private static final ProductDto DTO = ProductDto.builder()
            .id(1L)
            .title("Laptop")
            .description("Gaming Laptop")
            .unitPrice(new BigDecimal("999.99"))
            .build();

    @Mock
    private ProductMapper productMapper;

    @Test
    public void Mapper() {
        when(productMapper.mapProductEntityToDto(ENTITY)).thenReturn(DTO);

        ProductDto dto = productMapper.mapProductEntityToDto(ENTITY);

        assertEquals(DTO, dto);
    }

    @Test
    public void MapperList() {
        List<ProductEntity> productEntities = List.of(ENTITY, ENTITY, ENTITY);
        List<ProductDto> setProductDtos = List.of(DTO, DTO, DTO);
        when(productMapper.mapProductEntityListToDtoList(productEntities)).thenReturn(setProductDtos);

        List<ProductDto> result = productMapper.mapProductEntityListToDtoList(productEntities);

        assertEquals(setProductDtos, result);
    }

    @Test
    public void MapperNullProperty() {
        ProductEntity changedProductEntity = ENTITY;
        changedProductEntity.setTitle(null);
        ProductDto changedDTO = ProductDto.builder()
                .id(1L)
                .description("Gaming Laptop")
                .unitPrice(new BigDecimal("999.99"))
                .build();
        when(productMapper.mapProductEntityToDto(changedProductEntity)).thenReturn(changedDTO);

        ProductDto result = productMapper.mapProductEntityToDto(changedProductEntity);

        assertEquals(changedDTO, result);
    }

    @Test
    public void MapperNull() {
        ProductEntity emptyProductEntity = new ProductEntity();
        ProductDto emptyDTO = ProductDto.builder().build();
        when(productMapper.mapProductEntityToDto(emptyProductEntity)).thenReturn(emptyDTO);

        ProductDto result = productMapper.mapProductEntityToDto(emptyProductEntity);

        assertEquals(emptyDTO, result);
    }
}
