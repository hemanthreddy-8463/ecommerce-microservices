package com.ekart.order_service.service;

import com.ekart.order_service.dto.OrderRequest;
import com.ekart.order_service.dto.OrderResponse;
import org.springframework.stereotype.Service;

import com.ekart.order_service.entity.Orders;
import com.ekart.order_service.repository.OrderRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public OrderResponse placeOrder(OrderRequest req) {

        Orders order = new Orders();
        order.setProductIds(req.getProductIds());
        order.setTotalAmount(req.getTotalAmount());
        order.setStatus("CREATED");

        Orders saved = repo.save(order);

        return mapToResponse(saved);
    }

    // GET ALL
    public List<OrderResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public OrderResponse getById(Long id) {
        Orders order = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return mapToResponse(order);
    }

    // UPDATE
    public OrderResponse update(Long id, OrderRequest req) {
        Orders order = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setProductIds(req.getProductIds());
        order.setTotalAmount(req.getTotalAmount());
        order.setStatus(req.getStatus());

        return mapToResponse(repo.save(order));
    }

    // DELETE
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // MAPPER
    private OrderResponse mapToResponse(Orders order) {
        OrderResponse res = new OrderResponse();
        res.setId(order.getId());
        res.setProductIds(order.getProductIds());
        res.setTotalAmount(order.getTotalAmount());
        res.setStatus(order.getStatus());
        return res;
    }}