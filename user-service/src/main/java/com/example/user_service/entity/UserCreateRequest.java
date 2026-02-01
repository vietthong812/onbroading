package com.example.user_service.entity;

import lombok.Data;

@Data
public class UserCreateRequest {
    private String username;
    private String phone;
}
