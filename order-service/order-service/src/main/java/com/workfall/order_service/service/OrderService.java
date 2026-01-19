package com.workfall.order_service.service;

import com.workfall.securitylib.Role;
import com.workfall.securitylib.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final WebClient.Builder builder;
    private final JwtUtil jwtUtil;

    public String getOrder(){
        //generating service token
        String serviceToken = jwtUtil.generateToken("order-service",
                List.of(Role.SERVICE.name()));

        return builder.baseUrl("lb://product-service").build()
                .get()
                .uri("/products/getProduct")
                .header("Authorization", "Bearer "+serviceToken)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

}
