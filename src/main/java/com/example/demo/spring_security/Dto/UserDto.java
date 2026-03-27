package com.example.demo.spring_security.Dto;

import java.util.Set;

import com.example.demo.spring_security.entity.Role;
import com.example.demo.spring_security.enums.RoleEnum;

import lombok.Getter;

@Getter
public class UserDto {
    private String username;
    private String password;

    private  Set<RoleEnum> role;



}
