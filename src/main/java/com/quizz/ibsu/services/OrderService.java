package com.quizz.ibsu.services;

import com.quizz.ibsu.entities.Order;
import com.quizz.ibsu.entities.OrderStatus;
import com.quizz.ibsu.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public List<Order> findOrders(String name, OrderStatus status) {
        String searchName = (name == null) ? "" : name;
        return orderRepository.searchOrders(searchName, status);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

}
