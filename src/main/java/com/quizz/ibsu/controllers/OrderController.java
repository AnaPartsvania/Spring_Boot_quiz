package com.quizz.ibsu.controllers;

import com.quizz.ibsu.entities.Order;
import com.quizz.ibsu.entities.OrderStatus;
import com.quizz.ibsu.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/search")
    public ResponseEntity<List<Order>> searchOrders(
            @RequestParam String name,
            @RequestParam OrderStatus status) {

        List<Order> results = orderService.findOrders(name, status);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/all")
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) throws Exception {
        return orderService.getOrderById(id);
    }

    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) throws Exception {
        return orderService.createOrder(order);
    }
}
