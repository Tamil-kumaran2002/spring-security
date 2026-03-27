package com.example.demo.spring_security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.spring_security.entity.User;

public interface UserRepsitory extends JpaRepository<User,Long> {

   Optional<User> findByUsername(String username);

}
