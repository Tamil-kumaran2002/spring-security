package com.example.demo.spring_security.entity;

import java.util.Set;

import com.example.demo.spring_security.enums.PermissionEnum;
import com.example.demo.spring_security.enums.RoleEnum;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Role {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY) 
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true)
    private RoleEnum name;

    @ElementCollection(targetClass = PermissionEnum.class,  fetch = FetchType.EAGER)
     @Enumerated(EnumType.STRING)
     private Set<PermissionEnum> permission;
    



}
