package com.example.ordertracker.service;

import com.example.ordertracker.repository.OrderRepository;
import com.example.ordertracker.entity.Order;
import com.example.ordertracker.model.OrderStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service

public class OrderService {
    private final OrderRepository orderRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public OrderService(OrderRepository orderRepository, SimpMessagingTemplate messagingTemplate) {
        this.orderRepository = orderRepository;
        this.messagingTemplate = messagingTemplate;
    }

    public Order createOrder(String customerName) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setStatus(OrderStatus.PLACED);
        order.setUpdatedAt(LocalDateTime.now());
        Order saved = orderRepository.save(order);
        messagingTemplate.convertAndSend("/topic/order/" + saved.getId(), saved);
        return saved;
    }
    public Order  updateOrderStatus(Long orderId, OrderStatus status){
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        Order updated = orderRepository.save(order);
        messagingTemplate.convertAndSend("/topic/order/"+order.getId(),updated);
        return updated;
    }
}
