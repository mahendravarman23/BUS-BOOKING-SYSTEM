package com.busbooking.controller;

import com.busbooking.entity.User;
import com.busbooking.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginUser) {
        Optional<User> user = userService.findByPhone(loginUser.getPhone());
        
        if (user.isEmpty()) {
            return ResponseEntity.status(404).body("User not found! Please register first.");
        }
        
        if (!userService.checkPassword(user.get(), loginUser.getPassword())) {
            return ResponseEntity.status(401).body("Invalid Password! Please try again.");
        }
        
        return ResponseEntity.ok(user.get());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.findByPhone(user.getPhone()).isPresent()) {
            return ResponseEntity.status(400).body("Phone already registered");
        }
        return ResponseEntity.ok(userService.register(user));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
