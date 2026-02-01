-- Database Schema for Flash Delivery Beiyang (闪送北洋)

CREATE DATABASE IF NOT EXISTS quick_send;
USE quick_send;

-- Users Table (Students and Riders)
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL, -- In production, use BCrypt
    role ENUM('STUDENT', 'RIDER', 'ADMIN') NOT NULL DEFAULT 'STUDENT',
    phone VARCHAR(20) NOT NULL,
    nickname VARCHAR(50),
    avatar_url VARCHAR(255),
    balance DECIMAL(10, 2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Rider Statistics Table
CREATE TABLE IF NOT EXISTS rider_stats (
    user_id BIGINT PRIMARY KEY,
    level ENUM('BRONZE', 'SILVER', 'GOLD') DEFAULT 'BRONZE',
    total_orders INT DEFAULT 0,
    rating DECIMAL(3, 2) DEFAULT 5.00,
    on_time_rate DECIMAL(5, 2) DEFAULT 100.00,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Orders Table
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_no VARCHAR(64) NOT NULL UNIQUE, -- Unique Order ID
    student_id BIGINT NOT NULL,
    rider_id BIGINT, -- Nullable until accepted
    
    -- Order Details
    pickup_code VARCHAR(50), -- SMS Code or Pickup Number
    pickup_location VARCHAR(100) NOT NULL,
    delivery_location VARCHAR(100) NOT NULL,
    description TEXT, -- Special instructions
    
    -- Status
    status ENUM('PENDING', 'ACCEPTED', 'PICKED_UP', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    
    -- Pricing
    price DECIMAL(10, 2) NOT NULL,
    tip DECIMAL(10, 2) DEFAULT 0.00,
    
    -- Timestamps
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    accepted_at TIMESTAMP,
    picked_up_at TIMESTAMP,
    delivered_at TIMESTAMP,
    
    -- Images
    pickup_proof_url VARCHAR(255), -- Photo proof when picking up
    
    FOREIGN KEY (student_id) REFERENCES users(id),
    FOREIGN KEY (rider_id) REFERENCES users(id)
);

-- Transactions/Wallet Log (Simplified)
CREATE TABLE IF NOT EXISTS transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL, -- Positive for income, negative for payment
    type ENUM('DEPOSIT', 'WITHDRAWAL', 'PAYMENT', 'INCOME') NOT NULL,
    related_order_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (related_order_id) REFERENCES orders(id)
);

-- Insert Mock Data
INSERT INTO users (username, password, role, phone, nickname, balance) VALUES 
('student1', '123456', 'STUDENT', '13800138000', 'Alice', 100.00),
('rider1', '123456', 'RIDER', '13900139000', 'Bob', 50.00);

INSERT INTO rider_stats (user_id, level, total_orders, rating) VALUES 
(2, 'SILVER', 150, 4.8);
