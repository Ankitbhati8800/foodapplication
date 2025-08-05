package com.example.demo;

import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FoodapplicationApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodapplicationApplication.class, args);
    }

    @Bean
    public CommandLineRunner createAdmin(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (adminRepository.findByUsername("admin").isEmpty()) {
                // Encrypt the password before storing
                String encodedPassword = passwordEncoder.encode("admin123");
                Admin admin = new Admin("admin", encodedPassword);
                adminRepository.save(admin);
                System.out.println("✅ Default admin created: Username - admin, Password - admin123 (Encrypted)");
            }
        };
    }
}
