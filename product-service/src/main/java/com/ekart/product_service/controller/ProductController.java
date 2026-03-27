package com.ekart.product_service.controller;

import java.util.List;

import com.ekart.product_service.dto.ProductRequest;
import com.ekart.product_service.dto.ProductResponse;
import org.springframework.web.bind.annotation.*;
import com.ekart.product_service.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductResponse create(@RequestBody ProductRequest req) {
        return service.create(req);
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable String id, @RequestBody ProductRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Deleted Successfully";
    }

    @GetMapping("/search")
    public List<ProductResponse> search(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/category/{category}")
    public List<ProductResponse> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/{id}/stock")
    public int getStock(@PathVariable String id) {
        return service.getStock(id);
    }

    @PutMapping("/{id}/stock")
    public String updateStock(@PathVariable String id, @RequestParam int quantity) {
        service.updateStock(id, quantity);
        return "Stock Updated";
    }
}
