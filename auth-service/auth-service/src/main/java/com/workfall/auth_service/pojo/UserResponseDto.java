package com.workfall.auth_service.pojo;

import lombok.Data;

import java.util.List;

@Data
public class UserResponseDto {

    private String name;
    private String email;
    private String password;
    private List<String> roles;
}
