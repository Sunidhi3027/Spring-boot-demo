package com.sunidhi.databasedemo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.sunidhi.databasedemo.entity.User;
import com.sunidhi.databasedemo.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // READ all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
