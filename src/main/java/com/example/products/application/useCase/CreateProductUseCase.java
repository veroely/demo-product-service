package com.example.products.application.useCase;

import com.example.products.application.port.in.CreateProductPort;

public class CreateProductUseCase implements CreateProductPort {
    private final SaveProductPort saveProductPort;

    public CreateProductUseCase(SaveProductPort saveProductPort) {
        this.saveProductPort = saveProductPort;
    }

    @Override
    public Product execute(Product product) {
        return saveProductPort.save(product);
    }
}
