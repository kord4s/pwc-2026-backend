package com.example.pwc2026.controller;

import com.example.pwc2026.exception.ResourceNotFoundException;
import com.example.pwc2026.model.Order;
import com.example.pwc2026.security.FirebaseUser;
import com.example.pwc2026.service.OrderService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getMyOrders(@AuthenticationPrincipal FirebaseUser user) throws ExecutionException, InterruptedException {
        return orderService.getOrdersByUserId(user.getUid());
    }

    @GetMapping("/user/{id}")
    public List<Order> getUserOrders(@PathVariable String id) throws ExecutionException, InterruptedException{
        List<Order> orders = orderService.getOrdersByUserId(id);
        if(orders.size() == 0){
            throw new ResourceNotFoundException("Application not found any orders for user with id " + id);
        }
        return orders;
    }

    @GetMapping("/id/{id}")
    public Order getOrderById(@PathVariable String id) throws ExecutionException, InterruptedException{
        Order order = orderService.getOrderById(id);
        if(order == null){
            throw new ResourceNotFoundException("Order with id " + id + " not found");
        }
        return order;
    }

    @PostMapping
    public boolean addOrUpdateOrder(@AuthenticationPrincipal FirebaseUser user, @RequestBody Order order) throws ExecutionException, InterruptedException {
        order.setUserId(user.getUid());
        System.out.println(order.getItems());
        return orderService.createOrder(order);
    }

    @DeleteMapping("/{id}")
    public boolean deleteOrder(@PathVariable String id) throws ExecutionException, InterruptedException {
        return orderService.deleteOrder(id);
    }
}
