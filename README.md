# Demo Product Service
Java 21, Spring Boot 4.0.0, WebFlux, H2/R2DBC. Base de laboratorio; actualizar a una versión aprobada antes de uso real.

## Ejecutar
`mvn clean verify` y `mvn spring-boot:run`.

`curl -X POST http://localhost:8080/api/v1/products -H 'Content-Type: application/json' -d '{"name":"Cafe","price":5,"stock":10,"status":true}'`

`curl http://localhost:8080/api/v1/products`

## GitHub
Crear repositorio vacío, ejecutar git init -b main, git add ., git commit -m "Initial demo", git remote add origin URL_DEL_REPOSITORIO, git push -u origin main.

## PR de laboratorio
Crear cada rama desde main. No fusionar cambios negativos.
- feature/domain-violation: agregar @org.springframework.stereotype.Component al record Product. ArchUnit debe fallar.
- feature/failing-test: cambiar price.signum()<=0 a price.signum()<0. ProductTest debe fallar.
- feature/port-violation: agregar una dependencia de ProductService hacia infrastructure.out.Rows. ArchUnit debe fallar.
- feature/product-search: implementar búsqueda por nombre y agregar pruebas. CI debe pasar.
- Otros escenarios (bloqueo reactivo, Snyk, cobertura, contrato) requieren controles adicionales; no están automatizados en esta base.

No se ejecutó Maven en el entorno de generación. El contrato OpenAPI y la integración Snyk quedan pendientes. H2 es temporal y no apta para producción.
