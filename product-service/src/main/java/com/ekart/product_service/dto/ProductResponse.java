package com.ekart.product_service.dto;

import lombok.Data;

@Data
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private double price;
    private String category;
    private int stock;
}
