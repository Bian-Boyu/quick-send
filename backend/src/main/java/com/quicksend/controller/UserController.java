package com.quicksend.controller;

import com.quicksend.common.Result;
import com.quicksend.entity.User;
import com.quicksend.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User loginUser) {
        User user = userMapper.findByUsername(loginUser.getUsername());
        if (user != null && user.getPassword().equals(loginUser.getPassword())) {
            return Result.success(user);
        }
        return Result.error("Invalid username or password");
    }
}
