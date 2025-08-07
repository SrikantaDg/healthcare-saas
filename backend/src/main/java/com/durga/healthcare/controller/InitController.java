package com.durga.healthcare.controller;

import com.durga.healthcare.model.User;
import com.durga.healthcare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api/init")
public class InitController {

    @Autowired
    private UserRepository userRepository;

    // This will run once when the app starts
    @PostConstruct
    public void initData() {
        if (userRepository.count() == 0) {
            User user = new User();
            user.setUsername("admin");
            user.setEmail("admin@healthcare.com");
            user.setRole("ADMIN");

            userRepository.save(user);
            System.out.println("✅ Admin user inserted into MongoDB.");
        } else {
            System.out.println("ℹ️ Users already exist, skipping init.");
        }
    }

    @GetMapping
    public String testInit() {
        return "Init API: Ready";
    }
}

