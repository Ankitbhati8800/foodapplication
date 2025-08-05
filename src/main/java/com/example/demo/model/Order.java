package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders") // Explicitly naming the table
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;  // Renamed from 'user' to 'username' to avoid conflicts

    @Column(name = "food_item", nullable = false)
    private String foodItem;

    @Column(nullable = false)
    private double price;

    @Column(name = "order_time", nullable = false)
    private LocalDateTime orderTime;

    // Default Constructor (required by JPA)
    public Order() {}

    // Parameterized Constructor
    public Order(String username, String foodItem, double price, LocalDateTime orderTime) {
        this.username = username;
        this.foodItem = foodItem;
        this.price = price;
        this.orderTime = orderTime;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFoodItem() { return foodItem; }
    public void setFoodItem(String foodItem) { this.foodItem = foodItem; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }

    // ToString Method (for debugging)
    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", foodItem='" + foodItem + '\'' +
                ", price=" + price +
                ", orderTime=" + orderTime +
                '}';
    }
}
