package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    private final List<Promotion> promotions = Arrays.asList(
            new Promotion("UP TO 60% OFF", "with free delivery", "no cooking JULY", "/images/promotion1.png"),
            new Promotion("Deal of the day", "Burger King", "EVERYTHING AT ₹129 only", "/images/burger_king_deal.png"),
            new Promotion("Deal of the day", "Bikkgane Biryani", "BIRYANIS FROM ₹169 only", "/images/bikkgane_biryani.png"),
            new Promotion("1,40,000+ valets vaccinated!", "Learn more →", null, "/images/vaccination_banner.png")
            // Add more promotions as needed
    );

    private final List<Category> categories = Arrays.asList(
            new Category("Healthy", "/images/healthy.png"),
            new Category("Home Style", "/images/home_style.png"),
            new Category("Pizza", "/images/pizza.png"),
            new Category("Chicken", "/images/chicken.png"),
            new Category("Burger", "/images/burger.png"),
            new Category("Paneer", "/images/paneer.png"),
            new Category("Rolls", "/images/rolls.png"),
            new Category("Momos", "/images/momos.png")
            // Add more categories as needed
    );

    @GetMapping("/")
    public String homePage(Model model, @RequestParam(defaultValue = "Greater Noida, Uttar Pradesh, India") String currentLocation) {
        model.addAttribute("currentLocation", currentLocation);
        model.addAttribute("promotions", promotions);
        model.addAttribute("categories", categories);
        return "index";
    }

    @GetMapping("/adminlogin")
    public String adminLogin() {
        return "adminlogin";
    }

    @GetMapping("/adminregister")
    public String adminRegister() {
        return "adminregister";
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

    @GetMapping("/food")
    public String foodPage() {
        return "food";
    }

    @GetMapping("/myorder")
    public String myOrder() {
        return "myorder";
    }

    @GetMapping("/updatefood")
    public String updateFood() {
        return "updatefood";
    }

    @GetMapping("/userlogin")
    public String userLogin() {
        return "userlogin";
    }

    @GetMapping("/userregister")
    public String userRegister() {
        return "userregister";
    }

    // Helper classes to pass data to the template
    public static class Promotion {
        private String title;
        private String subtitle;
        private String description;
        private String imageUrl;

        public Promotion(String title, String subtitle, String description, String imageUrl) {
            this.title = title;
            this.subtitle = subtitle;
            this.description = description;
            this.imageUrl = imageUrl;
        }

        public String getTitle() {
            return title;
        }

        public String getSubtitle() {
            return subtitle;
        }

        public String getDescription() {
            return description;
        }

        public String getImageUrl() {
            return imageUrl;
        }
    }

    public static class Category {
        private String name;
        private String imageUrl;

        public Category(String name, String imageUrl) {
            this.name = name;
            this.imageUrl = imageUrl;
        }

        public String getName() {
            return name;
        }

        public String getImageUrl() {
            return imageUrl;
        }
    }
}