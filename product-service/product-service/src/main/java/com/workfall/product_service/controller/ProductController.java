package com.workfall.product_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
@PreAuthorize("hasRole('SERVICE')")
public class ProductController {
    @Value("${server.port}")
    private int port;

    @GetMapping("/getProduct")
    public String getProduct(){
        return "product returned from port :" + port;
    }
}
