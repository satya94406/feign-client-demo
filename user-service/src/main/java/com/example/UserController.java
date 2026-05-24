package com.example;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final OrderClient orderClient;

    public UserController(OrderClient orderClient) {
        this.orderClient = orderClient;
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable int id) {

        return new UserResponse(
                id,
                "Satya",
                orderClient.getOrders(id)
        );
    }
}
