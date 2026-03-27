package com.ekart.product_service.mapper;

import com.ekart.product_service.dto.ProductRequest;
import com.ekart.product_service.dto.ProductResponse;
import com.ekart.product_service.model.Product;

public class ProductMapper {
    public static Product toEntity(ProductRequest req) {
        Product p = new Product();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setCategory(req.getCategory());
        p.setStock(req.getStock());
        return p;
    }

    public static ProductResponse toResponse(Product p) {
        ProductResponse res = new ProductResponse();
        res.setId(p.getId());
        res.setName(p.getName());
        res.setDescription(p.getDescription());
        res.setPrice(p.getPrice());
        res.setCategory(p.getCategory());
        res.setStock(p.getStock());
        return res;
    }
}
