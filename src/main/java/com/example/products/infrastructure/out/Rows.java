package com.example.products.infrastructure.out;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
public interface Rows extends ReactiveCrudRepository<ProductRow,Long> {}
