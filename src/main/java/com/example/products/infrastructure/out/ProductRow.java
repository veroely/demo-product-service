package com.example.products.infrastructure.out;
import java.math.BigDecimal;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
@Table("products") public record ProductRow(@Id Long id,String name,String description,BigDecimal price,int stock,boolean status) {}
