package com.quicksend.mapper;

import com.quicksend.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    @Insert("INSERT INTO orders (order_no, student_id, pickup_code, pickup_location, delivery_location, description, status, price, tip) " +
            "VALUES (#{orderNo}, #{studentId}, #{pickupCode}, #{pickupLocation}, #{deliveryLocation}, #{description}, #{status}, #{price}, #{tip})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Order order);

    @Select("SELECT * FROM orders WHERE status = 'PENDING' ORDER BY created_at DESC")
    List<Order> findPendingOrders();

    @Select("SELECT * FROM orders WHERE rider_id = #{riderId} ORDER BY created_at DESC")
    List<Order> findByRiderId(Long riderId);
    
    @Select("SELECT * FROM orders WHERE student_id = #{studentId} ORDER BY created_at DESC")
    List<Order> findByStudentId(Long studentId);

    @Update("UPDATE orders SET status = #{status}, rider_id = #{riderId}, accepted_at = NOW() WHERE id = #{id}")
    void updateStatusAndRider(@Param("id") Long id, @Param("status") String status, @Param("riderId") Long riderId);
    
    @Update("UPDATE orders SET status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") String status);
}
