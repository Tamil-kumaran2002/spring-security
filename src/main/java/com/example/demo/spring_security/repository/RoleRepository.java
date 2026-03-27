package com.example.demo.spring_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.spring_security.entity.Role;
import com.example.demo.spring_security.enums.RoleEnum;

public interface RoleRepository  extends  JpaRepository<Role,Long>{

    Role findByName(RoleEnum admin);

}
