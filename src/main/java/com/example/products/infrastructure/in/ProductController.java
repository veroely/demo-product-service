package com.example.products.infrastructure.in;
import com.example.products.domain.Product;
import com.example.products.application.port.in.ProductUseCase;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import reactor.core.publisher.*;
import java.math.BigDecimal;
@RestController @RequestMapping("/api/v1/products") public class ProductController {
 private final ProductUseCase useCase; public ProductController(ProductUseCase useCase) {this.useCase=useCase;}
 public record Body(String name,String description,BigDecimal price,int stock,boolean status) { Product toProduct(Long id) {return new Product(id,name,description,price,stock,status);} }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mono<Product> create(@RequestBody Body b) {return Mono.defer(()->useCase.save(b.toProduct(null)));}
 @GetMapping public Flux<Product> all() {return useCase.all();}
 @GetMapping("/{id}") public Mono<ResponseEntity<Product>> find(@PathVariable Long id) {return useCase.find(id).map(ResponseEntity::ok).defaultIfEmpty(ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public Mono<ResponseEntity<Product>> update(@PathVariable Long id,@RequestBody Body b) {return useCase.find(id).flatMap(old->useCase.save(b.toProduct(id))).map(ResponseEntity::ok).defaultIfEmpty(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public Mono<Void> delete(@PathVariable Long id) {return useCase.delete(id);}
 @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) public String invalid(IllegalArgumentException e) {return e.getMessage();}
}
