package com.example.product_manager.configuration;

import com.example.product_manager.entity.ProductEntity;
import com.example.product_manager.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class ProductDataConfiguration {
    private final ProductRepository productRepository;

    public ProductDataConfiguration(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void seedProductData() {
        System.out.println("Seeding Products..."); // type 'sout'

        ProductEntity p1 = new ProductEntity(null, "Wireless Headphones", "High-quality Bluetooth headphones with noise cancellation", new BigDecimal("89.99"));
        ProductEntity p2 = new ProductEntity(null, "USB-C Cable", "Fast charging cable compatible with all USB-C devices", new BigDecimal("12.99"));
        ProductEntity p3 = new ProductEntity(null, "Portable Charger", "20000mAh power bank with dual USB ports", new BigDecimal("34.99"));
        ProductEntity p4 = new ProductEntity(null, "Phone Screen Protector", "Tempered glass screen protector with easy installation", new BigDecimal("9.99"));
        ProductEntity p5 = new ProductEntity(null, "Laptop Stand", "Adjustable aluminum laptop stand for ergonomic setup", new BigDecimal("49.99"));
        ProductEntity p6 = new ProductEntity(null, "Wireless Mouse", "Compact Bluetooth mouse with long battery life", new BigDecimal("24.99"));
        ProductEntity p7 = new ProductEntity(null, "Phone Case", "Durable protective phone case with shock absorption", new BigDecimal("19.99"));
        ProductEntity p8 = new ProductEntity(null, "Mechanical Keyboard", "RGB mechanical keyboard with custom switches", new BigDecimal("129.99"));

        productRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6, p7, p8));
    }
}
