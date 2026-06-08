package com.ecommerce.user_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping
    public List<String> getUsers() {
        return Arrays.asList("Sai", "Ram", "Krishna");
    }

    @PostMapping
    public String createUser(@RequestBody String name) {
        return "User created: " + name;
    }
}