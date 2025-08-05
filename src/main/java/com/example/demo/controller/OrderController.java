package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(final OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String viewOrders(Model model) {
        List<Order> orders = orderRepository.findAll();
        model.addAttribute("orders", orders);
        return "myorder";  // Fixed path issue
    }

    @PostMapping("/place")
    public String placeOrder(@RequestParam(value = "username", required = false) String username,
                             @RequestParam(value = "foodItem", required = false) String foodItem,
                             @RequestParam(value = "price", required = false) Double price,
                             Model model) {

        if (username == null || username.trim().isEmpty() ||
            foodItem == null || foodItem.trim().isEmpty() ||
            price == null || price <= 0) {
            model.addAttribute("error", "Invalid order details! Please check your input.");
            return "checkout";
        }

        Order newOrder = new Order(username.trim(), foodItem.trim(), price, LocalDateTime.now());
        orderRepository.save(newOrder);

        model.addAttribute("message", "Order placed successfully!");
        model.addAttribute("tagline", "Hum khana nahi, pyar paroste.");
        model.addAttribute("credits", "An application by Thakur Ankit Bhati.");

        return "checkout";
    }
}
