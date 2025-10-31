package com.example.reactiveproducts.service;

import com.example.reactiveproducts.model.Product;
import com.example.reactiveproducts.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Flux<Product> getAllProducts() {
        return repo.findAll();
    }

    public Mono<Product> getProductById(String id) {
        return repo.findById(id);
    }
}
