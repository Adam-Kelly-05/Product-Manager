package com.example.product_manager.entity.RequestBodys;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateProductEntity {
    @NotNull
    private String title;

    @NotNull
    private String description;

    @NotNull
    private BigDecimal unitPrice;
}
