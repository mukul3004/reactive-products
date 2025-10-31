package com.example.reactiveproducts.controller;

import com.example.reactiveproducts.model.Product;
import com.example.reactiveproducts.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService svc;

    public ProductController(ProductService svc) {
        this.svc = svc;
    }

    // Return all products as application/stream+json or regular JSON array depending on client
    @GetMapping(produces = MediaType.APPLICATION_NDJSON_VALUE)
    public Flux<Product> getAllProducts() {
        return svc.getAllProducts();
    }

    // Return single product
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Product> getProductById(@PathVariable String id) {
        return svc.getProductById(id)
                  .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")));
    }
}
