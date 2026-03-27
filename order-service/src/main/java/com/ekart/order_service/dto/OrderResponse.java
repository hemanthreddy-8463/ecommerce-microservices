package com.ekart.order_service.dto;

import lombok.Data;

import java.util.List;


@Data
public class OrderResponse {
    private Long id;
    private List<String> productIds;
    private double totalAmount;
    private String status;
}
