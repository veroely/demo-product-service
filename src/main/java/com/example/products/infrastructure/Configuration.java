package com.example.products.infrastructure;
import com.example.products.application.ProductService;
import com.example.products.application.port.out.ProductRepository;
import org.springframework.context.annotation.Bean;
@org.springframework.context.annotation.Configuration public class Configuration { @Bean ProductService productService(ProductRepository repository) { return new ProductService(repository); } }
