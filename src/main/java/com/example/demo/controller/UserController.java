package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user/login")
    public String userLogin() {
        return "userlogin";
    }

    @GetMapping("/user/register")
    public String userRegister() {
        return "userregister";
    }
}
