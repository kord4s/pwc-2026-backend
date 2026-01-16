package com.example.pwc2026.service;

import com.example.pwc2026.model.Order;
import com.example.pwc2026.model.OrderStatus;
import com.example.pwc2026.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() throws ExecutionException, InterruptedException {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByUserId(String id) throws ExecutionException, InterruptedException {
        return orderRepository.findAllByUserId(id);
    }

    public Order getOrderById(String id) throws ExecutionException, InterruptedException{
        return orderRepository.findByOrderId(id);
    }

    public boolean createOrder(Order order) throws ExecutionException, InterruptedException {
        if(order.getStatus() == null){
            order.setStatus(OrderStatus.NEW);
        }

        if (order.getDate() == null) {
            order.setDate(new Date().toString());
        }
        return orderRepository.save(order);
    }

    public boolean deleteOrder(String id) throws ExecutionException, InterruptedException {
        return orderRepository.delete(id);
    }
}
