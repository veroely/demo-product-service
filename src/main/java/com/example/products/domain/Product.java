package com.example.products.domain;

import java.math.BigDecimal;

public record Product(
    String id,
    String name,
    BigDecimal price
) {
    public Product {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                "El precio debe ser válido"
            );
        }
    }
}
