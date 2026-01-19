package com.workfall.user_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserReq {
    private String name;
    private String email;
    private String password;


}
