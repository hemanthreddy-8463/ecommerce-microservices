package com.ekart.order_service.service;

import org.springframework.stereotype.Service;

import com.ekart.order_service.entity.Orders;
import com.ekart.order_service.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Orders placeOrder(Orders order) {
        return repo.save(order);
    }
}