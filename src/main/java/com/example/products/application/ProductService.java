package com.example.products.application;

import com.example.products.domain.Product;
import com.example.products.application.port.in.ProductUseCase;
import com.example.products.application.port.out.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.*;

@Service
public class ProductService implements ProductUseCase {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Mono<Product> save(Product p) {
        return repository.save(p);
    }

    public Mono<Product> find(Long id) {
        return repository.find(id);
    }

    public Flux<Product> all() {
        return repository.all();
    }

    public Mono<Void> delete(Long id) {
        return repository.delete(id);
    }
}
