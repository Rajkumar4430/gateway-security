package com.workfall.user_service.controller;

import com.workfall.securitylib.Role;
import com.workfall.user_service.dto.UserReq;
import com.workfall.user_service.dto.UserResponse;
import com.workfall.user_service.entity.User;
import com.workfall.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final PasswordEncoder encoder;

    //registering a user
    @PostMapping("/register")
    public ResponseEntity<UserResponse> create(@RequestBody UserReq req){
        req.setPassword(encoder.encode(req.getPassword()));

        return ResponseEntity.ok(userService.create(req));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserResponse>> getUsers(){
        return ResponseEntity.ok(userService.getAllusers());
    }

    //API to find user by name - which will be called during the login
    // from the Authentication controller by internal call
    @PreAuthorize("hasRole('SERVICE')")
    @GetMapping("/internal/{name}")
    public User getByName(@PathVariable String name){
        return userService.findByName(name);
    }
}
