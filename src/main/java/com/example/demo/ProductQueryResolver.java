package com.example.demo;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.Argument;

import java.util.List;

@Controller
public class ProductQueryResolver {

    private final ProductRepository productRepository;

    public ProductQueryResolver(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @QueryMapping
    public Product productById(@Argument String id) {
        return productRepository.getById(id);
    }

    @QueryMapping
    public List<Product> allProducts() {
        return productRepository.getAll();
    }
}

