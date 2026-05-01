package com.example.ordertracker.controller;

import com.example.ordertracker.model.OrderStatus;
import com.example.ordertracker.service.OrderService;
import com.example.ordertracker.entity.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping
    public Order createOrder(@RequestParam String customerName){
        return orderService.createOrder(customerName);
    }

    @PutMapping("/{id}/status")
    public Order updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderService.updateOrderStatus(id, status);
    }
}
