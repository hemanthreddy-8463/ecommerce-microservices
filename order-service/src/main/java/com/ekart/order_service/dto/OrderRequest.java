package com.ekart.order_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private List<String> productIds;
    private double totalAmount;
    private String status;
}
