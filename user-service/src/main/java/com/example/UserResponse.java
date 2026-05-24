package com.example;

import java.util.List;

public class UserResponse {

    private int id;
    private String name;
    private List<String> orders;

    public UserResponse(int id, String name, List<String> orders) {
        this.id = id;
        this.name = name;
        this.orders = orders;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getOrders() {
        return orders;
    }
}
