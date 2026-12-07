package com.example.products.application.useCase;

import com.example.products.application.port.in.CreateProductPort;
import com.example.products.application.port.in.ProductUseCase;
import com.example.products.domain.Product;
import reactor.core.publisher.Mono;

public class CreateProductUseCase implements CreateProductPort {
    private final ProductUseCase saveProductPort;

    public CreateProductUseCase(ProductUseCase saveProductPort) {
        this.saveProductPort = saveProductPort;
    }

    @Override
    public Mono<Product> execute(Product product) {
        return saveProductPort.save(product);
    }
}
