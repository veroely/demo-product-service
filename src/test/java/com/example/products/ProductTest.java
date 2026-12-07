package com.example.products;

import com.example.products.domain.Product;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test
    void rejectsZeroPrice() {
        assertThrows(IllegalArgumentException.class, () -> new Product(null, "Test", "", BigDecimal.ZERO, 1, true));
    }

    @Test
    void acceptsValidProduct() {
        assertDoesNotThrow(() -> new Product(null, "Test", "", BigDecimal.ONE, 1, true));
    }
}
