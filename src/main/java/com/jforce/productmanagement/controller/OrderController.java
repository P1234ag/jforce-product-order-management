package com.jforce.productmanagement.controller;

import com.jforce.productmanagement.entity.Order;
import com.jforce.productmanagement.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<Order> placeOrder(
            @PathVariable Long userId) {

        Order order = orderService.placeOrder(userId);

        return ResponseEntity.ok(order);
    }
}