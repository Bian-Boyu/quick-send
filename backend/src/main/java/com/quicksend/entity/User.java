package com.quicksend.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String role; // STUDENT, RIDER
    private String phone;
    private String nickname;
    private BigDecimal balance;
}
