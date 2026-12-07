package com.example.products.application.port.in;

import com.example.products.domain.Product;
import reactor.core.publisher.Mono;

public interface CreateProductPort {
    Mono<Product> execute(Product product);
}
