package com.example.demo.spring_security.controller;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.spring_security.Dto.AuthRequest;
import com.example.demo.spring_security.Dto.UserDto;
import com.example.demo.spring_security.entity.Role;
import com.example.demo.spring_security.entity.User;
import com.example.demo.spring_security.enums.RoleEnum;
import com.example.demo.spring_security.repository.RoleRepository;
import com.example.demo.spring_security.repository.UserRepsitory;
import com.example.demo.spring_security.security_config.JwtUtil;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
@RequestMapping("/auth")
public class AdminController {

    private final AuthenticationManager authenticationManager;

    @Autowired
    private UserRepsitory userRepsitory;

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtil utils;


    @Autowired
    private UserDetailsService userDetailsService;



    AdminController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }



    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(
        @RequestHeader("Authorization") String authHeader,
        @RequestBody UserDto dto)
        {
            String token =authHeader.replace("Bearer ", "");
            String Username =utils.extractUsername(token);
            User username =userRepsitory.findByUsername(Username).orElseThrow(() -> new RuntimeException("user not exist"));
 boolean isADmin = false;
           for(Role user:username.getRoles())
           {
           if(user.getName().equals(RoleEnum.ADMIN))
           {
            isADmin=true;
           }
           }
            
           if(!isADmin)
           {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
            .body("only admin can create user");
           }

           
           User newUser= new User();

           newUser.setUsername(dto.getUsername());
           newUser.setPassword(encoder.encode(dto.getPassword()));

           Set<Role> roles= new HashSet<>();
           
           for(RoleEnum role: dto.getRole())
           {
               Role userrole=roleRepository.findByName(role);

               roles.add(userrole);
           }
           newUser.setRoles(roles);

           userRepsitory.save(newUser);

           return ResponseEntity.ok("user created");

           

        }

       @PostMapping("/authenticate")
    public ResponseEntity<?> createToken(@RequestBody AuthRequest request) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
        } catch (Exception e) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = utils.generateToken(request.getUsername());

        return ResponseEntity.ok(Map.of("token", token));
    }
    
  
        @GetMapping("/{moduleName}")
    public ResponseEntity<?> accessModule(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable String moduleName) {

        String token = authHeader.replace("Bearer ", "");
        String username = utils.extractUsername(token);

        User user = userRepsitory.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean hasPermission = user.getRoles().stream()
                .flatMap(r -> r.getPermission().stream())
                .anyMatch(p -> p.name().equalsIgnoreCase(moduleName));

        if (!hasPermission) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You don't have permission to access this module");
        }

        return ResponseEntity.ok("Access granted to module: " + moduleName);
    }
    


    


}
