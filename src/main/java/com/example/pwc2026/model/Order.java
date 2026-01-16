package com.example.pwc2026.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private String id;
    private String userId;

    private List<OrderItem> items;
    private String date;
    private OrderStatus status;

    private BigDecimal price;

    public Order(){}
    public Order(String id, String userId, List<OrderItem> items, String date, OrderStatus status){
        this.id = id;
        this.userId = userId;
        this.items = items;
        this.date = date;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal getPrice() {return price;}

    public void setPrice(BigDecimal price) { this.price = price; }

    public static class OrderItem{
        @NotNull
        private String productId;
        @Min(value = 1, message = "Count needs to be positive")
        private int count;

        public OrderItem(){}
        public OrderItem(String productId, int count){
            this.productId = productId;
            this.count = count;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }
    }


}
