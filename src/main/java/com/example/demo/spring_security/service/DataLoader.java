package com.example.demo.spring_security.service;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.spring_security.entity.Role;
import com.example.demo.spring_security.entity.User;
import com.example.demo.spring_security.enums.PermissionEnum;
import com.example.demo.spring_security.enums.RoleEnum;
import com.example.demo.spring_security.repository.RoleRepository;
import com.example.demo.spring_security.repository.UserRepsitory;

@Component
public class DataLoader implements CommandLineRunner{
	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private UserRepsitory userRepository;

	@Autowired
	private PasswordEncoder encoder;
    public void run(String... args) throws Exception
   {
    
	if(roleRepository.count()==0){
     
		Role role=new Role();

		role.setName(RoleEnum.ADMIN);
		role.setPermission(
			Set.of(PermissionEnum.DASHBOARD, PermissionEnum.INVENTORY,
				PermissionEnum.REPORTS,PermissionEnum.SETTINGS)
			);
			roleRepository.save(role);

            Role user=new Role();
            user.setName(RoleEnum.USER);

            user.setPermission(Set.of(PermissionEnum.DASHBOARD));
          
		roleRepository.save(user);

	}

	if(userRepository.count()==0)
	{
		Role admin=roleRepository.findByName(RoleEnum.ADMIN);
		User user=new User();

		user.setUsername("admin");
		user.setPassword(encoder.encode("admin123"));
		user.setRoles(Set.of(admin));
        userRepository.save(user);

		System.out.println("admin credentials username=admin password=admin123");
	}

   }

}
