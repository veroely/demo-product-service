package com.example.products.infrastructure.out;
import com.example.products.domain.Product;
import com.example.products.application.port.out.ProductRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.*;
@Component public class Persistence implements ProductRepository {
 private final Rows rows; public Persistence(Rows rows) {this.rows=rows;}
 private Product map(ProductRow r) {return new Product(r.id(),r.name(),r.description(),r.price(),r.stock(),r.status());}
 public Mono<Product> save(Product p) {return rows.save(new ProductRow(p.id(),p.name(),p.description(),p.price(),p.stock(),p.status())).map(this::map);}
 public Mono<Product> find(Long id) {return rows.findById(id).map(this::map);}
 public Flux<Product> all() {return rows.findAll().map(this::map);}
 public Mono<Void> delete(Long id) {return rows.deleteById(id);}
}
