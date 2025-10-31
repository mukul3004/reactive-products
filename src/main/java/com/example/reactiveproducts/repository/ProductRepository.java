package com.example.reactiveproducts.repository;

import com.example.reactiveproducts.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ProductRepository {
    private final Map<String, Product> store = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // Seed some products
        store.put("1", new Product("1", "Wireless Mouse", 19.99));
        store.put("2", new Product("2", "Mechanical Keyboard", 79.99));
        store.put("3", new Product("3", "USB-C Hub", 29.50));
    }

    public Flux<Product> findAll() {
        // Convert collection to Flux
        return Flux.fromIterable(store.values());
    }

    public Mono<Product> findById(String id) {
        Product p = store.get(id);
        return p != null ? Mono.just(p) : Mono.empty();
    }
}
