package com.example._2.controller;

import com.example._2.entity.User;
import com.example._2.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UseController {

    private final UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // ID로 사용자 조회
    @GetMapping("/{email}")
    public User getUserById(@PathVariable(name = "email") String email) {
        return userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 새 사용자 생성
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }


}
