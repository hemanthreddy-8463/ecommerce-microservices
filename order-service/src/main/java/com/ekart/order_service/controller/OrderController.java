package com.ekart.order_service.controller;

import com.ekart.order_service.dto.OrderRequest;
import com.ekart.order_service.dto.OrderResponse;
import org.springframework.web.bind.annotation.*;

import com.ekart.order_service.entity.Orders;
import com.ekart.order_service.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponse place(@RequestBody OrderRequest order) {
        return service.placeOrder(order);
    }

    @GetMapping
    public List<OrderResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public OrderResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public OrderResponse update(@PathVariable Long id,
                                @RequestBody OrderRequest order) {
        return service.update(id, order);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Order deleted";
    }
}
