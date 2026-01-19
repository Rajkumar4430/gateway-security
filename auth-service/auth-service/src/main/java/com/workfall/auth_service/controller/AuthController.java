package com.workfall.auth_service.controller;

import com.workfall.auth_service.pojo.LoginReq;
import com.workfall.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    //when we give the login details it should generate the token
    //Before, it should call the user-service to verify the user details

    @PostMapping("/login")
    public String login(@RequestBody LoginReq req){
        return authService.getToken(req);
    }
}
