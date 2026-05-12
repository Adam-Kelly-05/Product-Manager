package com.example.product_manager.entity.RequestBodys;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateProductEntity {
    private String title;
    private String description;
    private BigDecimal unitPrice;
}
