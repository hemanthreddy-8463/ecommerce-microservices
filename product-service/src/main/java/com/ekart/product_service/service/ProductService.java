package com.ekart.product_service.service;


import java.util.List;
import java.util.stream.Collectors;

import com.ekart.product_service.dto.ProductRequest;
import com.ekart.product_service.dto.ProductResponse;
import com.ekart.product_service.exception.InsufficientStockException;
import com.ekart.product_service.exception.ProductNotFoundException;
import com.ekart.product_service.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import com.ekart.product_service.model.Product;
import com.ekart.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public ProductResponse create(ProductRequest req) {
        Product product = ProductMapper.toEntity(req);
        return ProductMapper.toResponse(repo.save(product));
    }

    public List<ProductResponse> getAll() {
        return repo.findAll().stream().map(ProductMapper::toResponse).toList();
    }

    public ProductResponse getById(String id) {
        Product p = repo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        return ProductMapper.toResponse(p);
    }

    public ProductResponse update(String id, ProductRequest req) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setCategory(req.getCategory());
        p.setStock(req.getStock());

        return ProductMapper.toResponse(repo.save(p));
    }

    public void delete(String id) {
        repo.deleteById(id);
    }

    public List<ProductResponse> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProductResponse> getByCategory(String category) {
        return repo.findByCategory(category)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    public int getStock(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id))
                .getStock();
    }

    public void updateStock(String id, int quantity) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        if (p.getStock() < quantity) {
            throw new InsufficientStockException("Not enough stock available");
        }
        p.setStock(p.getStock() - quantity);
        repo.save(p);
    }
}
