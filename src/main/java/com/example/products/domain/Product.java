package com.example.products.domain;

import java.math.BigDecimal;

public record Product(
        Long id,
        String name,
        String description,
        BigDecimal price,
        int stock,
        boolean status) {
    public Product {
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException(
                    "El precio debe ser válido"
            );
        }
    }
}
