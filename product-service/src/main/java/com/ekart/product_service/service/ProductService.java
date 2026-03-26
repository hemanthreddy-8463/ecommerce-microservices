package com.ekart.product_service.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.ekart.product_service.model.Product;
import com.ekart.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product p) {
        return repo.save(p);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}
