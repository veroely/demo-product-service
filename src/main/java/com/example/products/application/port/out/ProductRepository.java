package com.example.products.application.port.out;
import com.example.products.domain.Product;
import reactor.core.publisher.*;
public interface ProductRepository { Mono<Product> save(Product product); Mono<Product> find(Long id); Flux<Product> all(); Mono<Void> delete(Long id); }
