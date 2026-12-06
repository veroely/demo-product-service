package com.example.products.application.port.in;

import com.example.products.domain.Product;

public interface CreateProductPort {
    Product execute(Product product);
}
