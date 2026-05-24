package com.example;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping("/{id}")
    public List<String> getOrders(@PathVariable int id) {
        return List.of("Laptop", "Mobile", "Headphones");
    }
}
