package com.example.Smart.Courier.System.controller;

import com.example.Smart.Courier.System.model.Order;
import com.example.Smart.Courier.System.model.User;
import com.example.Smart.Courier.System.repository.OrderRepository;
import com.example.Smart.Courier.System.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired private UserRepository userRepository;

    @PostMapping("/place")
    public Order placeOrder(@RequestParam Long customerId) {
        User customer = userRepository.findById(customerId).orElseThrow();
        Order order = new Order(customer, LocalDateTime.now(), "PLACED");
        return orderRepository.save(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderRepository.findById(id).orElseThrow();
    }
}
