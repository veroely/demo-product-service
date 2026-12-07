package com.example.products.domain;

import java.math.BigDecimal;

public record Product(Long id, String name, String description, BigDecimal price, int stock, boolean status)
{
 public Product {
        if (name == null || name.isBlank() || price == null || price.signum() <= 0 || stock < 0)
            throw new IllegalArgumentException("Invalid product");
    }
}
