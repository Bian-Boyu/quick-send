package com.quicksend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan("com.quicksend.mapper")
public class QuickSendApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuickSendApplication.class, args);
    }

}
