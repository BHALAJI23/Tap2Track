package com.tap2track.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.tap2track.repository.UserRepository;
import com.tap2track.User;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public User login(@RequestBody User user) {

        User existing = userRepository.findByUsername(user.getUsername());

        if(existing != null && existing.getPassword().equals(user.getPassword())) {
            return existing;
        }

        return null;
    }
}
