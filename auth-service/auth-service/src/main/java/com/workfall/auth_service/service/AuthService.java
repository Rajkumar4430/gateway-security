package com.workfall.auth_service.service;

import com.workfall.auth_service.pojo.LoginReq;
import com.workfall.auth_service.pojo.UserResponseDto;
import com.workfall.securitylib.Role;
import com.workfall.securitylib.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final WebClient.Builder builder;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;


    public String getToken(LoginReq req)  {

        //Generating a service token
        String serviceToken = jwtUtil.generateToken("auth-service",
                List.of(Role.SERVICE.name()));

        UserResponseDto user= builder.baseUrl("lb://user-service").build()
                .get()
                .uri("/users/internal/" + req.getName())
                .header("Authorization","Bearer "+ serviceToken)
                .retrieve()
                .bodyToMono(UserResponseDto.class)
                .block();


        if(user == null || !encoder.matches(req.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid Credentials");
        }

        return jwtUtil.generateToken(user.getName(), user.getRoles());
    }
}
