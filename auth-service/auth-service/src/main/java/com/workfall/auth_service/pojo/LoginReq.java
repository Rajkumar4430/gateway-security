package com.workfall.auth_service.pojo;

import lombok.Data;

import java.util.List;

@Data
public class LoginReq {

    private String name;
    private String password;

}
