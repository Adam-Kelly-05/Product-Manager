package com.example.product_manager.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductDto {
    private long id;
    private String title;
    private String description;
    private BigDecimal unitPrice;
}
