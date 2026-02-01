package com.quicksend.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;
    private String orderNo;
    private Long studentId;
    private Long riderId;
    private String pickupCode;
    private String pickupLocation;
    private String deliveryLocation;
    private String description;
    private String status; // PENDING, ACCEPTED, PICKED_UP, DELIVERED
    private BigDecimal price;
    private BigDecimal tip;
    private LocalDateTime createdAt;
    private LocalDateTime acceptedAt;
    
    // Transient fields for display
    private String studentName;
    private String riderName;
}
