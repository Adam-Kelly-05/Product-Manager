package com.example.product_manager;

import com.example.product_manager.dto.ProductDto;
import com.example.product_manager.entity.ProductEntity;
import com.example.product_manager.mapper.ProductMapper;
import com.example.product_manager.repository.ProductRepository;
import com.example.product_manager.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectManagerServiceTests {

    private static final ProductEntity ENTITY = new ProductEntity(1L, "Laptop", "Gaming Laptop", new BigDecimal("999.99"));
    private static final ProductDto DTO = ProductDto.builder()
            .id(1L)
            .title("Laptop")
            .description("Gaming Laptop")
            .unitPrice(new BigDecimal("999.99"))
            .build();

    @Mock
    private ProductRepository productRepository;
    @Mock
    private ProductMapper productMapper;
    @InjectMocks
    private ProductService productService;

    @Test
    void GetAllProducts() {
        Page<ProductEntity> page = new PageImpl<>(List.of(ENTITY, ENTITY, ENTITY));
        when(productRepository.findAll(any(PageRequest.class))).thenReturn(page);
        when(productMapper.mapProductEntityListToDtoList(List.of(ENTITY, ENTITY, ENTITY))).thenReturn(List.of(DTO, DTO, DTO));

        List<ProductDto> result = productService.getAllProducts();

        assertEquals(List.of(DTO, DTO, DTO), result);
    }

    @Test
    void GetAllProductsEmpty() { // Products DB is empty, doesn't throw an error
        Page<ProductEntity> page = new PageImpl<>(List.of());
        when(productRepository.findAll(any(PageRequest.class))).thenReturn(page);

        List<ProductDto> result = productService.getAllProducts();

        assertEquals(List.of(), result);
    }

    @Test
    void GetProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(ENTITY));
        when(productMapper.mapProductEntityToDto(ENTITY)).thenReturn(DTO);
        ProductDto result = productService.getProductById(1L);

        assertEquals(DTO, result);
    }

    @Test
    void GetProductByInvalidId() { // Product 99999 does not exist
        when(productRepository.findById(99999L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.getProductById(99999L));
    }

    @Test
    void CreateValidProduct() {
        when(productRepository.save(any(ProductEntity.class))).thenReturn(ENTITY);
        when(productMapper.mapProductEntityToDto(any(ProductEntity.class))).thenReturn(DTO);

        ProductDto result = productService.createProduct("TestTitle", "TestDescription", new BigDecimal("999.99"));
        assertEquals(DTO, result);
    }

    @Test
    void CreateInvalidProduct() { // Title can not be equal to null
        BigDecimal unitPrice = new BigDecimal("999.99");
        assertThrows(IllegalArgumentException.class, () -> productService.createProduct(null, "TestDescription", unitPrice));
    }

    @Test
    void UpdateValidProduct() {
        ProductEntity newProductEntity = new ProductEntity(1L, "UPDATED TITLE", "Gaming Laptop", new BigDecimal("999.99"));
        ProductDto newProductDto = ProductDto.builder()
                .id(1L)
                .title("UPDATED TITLE")
                .description("Gaming Laptop")
                .unitPrice(new BigDecimal("999.99"))
                .build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(ENTITY));
        when(productRepository.save(any(ProductEntity.class))).thenReturn(newProductEntity);
        when(productMapper.mapProductEntityToDto(newProductEntity)).thenReturn(newProductDto);

        ProductDto result = productService.updateProductById(1L, "UPDATED TITLE", null, null);

        assertEquals(newProductDto, result);
    }

    @Test
    void UpdateInvalidProduct() { // Product 99999 does not exist
        when(productRepository.findById(99999L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.updateProductById(99999L, "UPDATED TITLE", null, null));
    }

    @Test
    void UpdateEmptyValidProduct() { // Can't Update with nothing to update
        assertThrows(IllegalArgumentException.class, () -> productService.updateProductById(1L, null, null, null));
    }

    @Test
    void deleteValidProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(ENTITY));
        when(productMapper.mapProductEntityToDto(ENTITY)).thenReturn(DTO);

        ProductDto result = productService.deleteProduct(1L);

        assertEquals(DTO, result);
    }

    @Test
    void deleteInvalidProduct() { // Product 99999 does not exist
        when(productRepository.findById(99999L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.deleteProduct(99999L));
    }
}
