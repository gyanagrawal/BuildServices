package com.example.ecommerce;

import java.util.List;

public class Order {
    private Long id;
    private Long userId;
    private List<Product> items;

    public Order() {}

    public Order(Long id, Long userId, List<Product> items) {
        this.id = id;
        this.userId = userId;
        this.items = items;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<Product> getItems() { return items; }
    public void setItems(List<Product> items) { this.items = items; }
}
