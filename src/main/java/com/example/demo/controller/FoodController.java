package com.example.demo.controller;

import com.example.demo.model.Food;
import com.example.demo.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/foods")
public class FoodController {

    @Autowired
    private FoodRepository foodRepository;

    @GetMapping  // Fixed issue by removing "/"
    public String listFoods(Model model) {
        model.addAttribute("foods", foodRepository.findAll());
        return "food";
    }

    @PostMapping("/add")
    public String addFood(@ModelAttribute Food food) {
        foodRepository.save(food);
        return "redirect:/foods";
    }
}
