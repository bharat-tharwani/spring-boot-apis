package com.example.demo;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ProductRepository {
    private final Map<String, Product> productMap = new HashMap<>();

    public ProductRepository() {
        productMap.put("1", new Product("1", "MacBook", 1299.99));
        productMap.put("2", new Product("2", "iPhone", 999.99));
    }

    public Product getById(String id) {
        return productMap.get(id);
    }

    public List<Product> getAll() {
        return new ArrayList<>(productMap.values());
    }
}

