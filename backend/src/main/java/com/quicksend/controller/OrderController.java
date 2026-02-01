package com.quicksend.controller;

import com.quicksend.common.Result;
import com.quicksend.entity.Order;
import com.quicksend.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/order")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    @PostMapping("/create")
    public Result<String> createOrder(@RequestBody Order order) {
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setStatus("PENDING");
        // Simple mock pricing
        order.setPrice(new BigDecimal("5.00")); 
        orderMapper.insert(order);
        return Result.success("Order created");
    }

    @GetMapping("/pending")
    public Result<List<Order>> getPendingOrders() {
        return Result.success(orderMapper.findPendingOrders());
    }

    @GetMapping("/my-orders")
    public Result<List<Order>> getMyOrders(@RequestParam Long userId, @RequestParam String role) {
        if ("RIDER".equals(role)) {
            return Result.success(orderMapper.findByRiderId(userId));
        } else {
            return Result.success(orderMapper.findByStudentId(userId));
        }
    }

    @PostMapping("/accept")
    public Result<String> acceptOrder(@RequestParam Long orderId, @RequestParam Long riderId) {
        orderMapper.updateStatusAndRider(orderId, "ACCEPTED", riderId);
        return Result.success("Order accepted");
    }
    
    @PostMapping("/complete")
    public Result<String> completeOrder(@RequestParam Long orderId) {
        orderMapper.updateStatus(orderId, "DELIVERED");
        return Result.success("Order completed");
    }
}
