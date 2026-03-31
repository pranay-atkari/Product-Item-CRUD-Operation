package com.Zest_Company_Project.Controller;

import com.Zest_Company_Project.DTO.RegisterRequest;
import com.Zest_Company_Project.Entity.User;
import com.Zest_Company_Project.Enum.Role;
import com.Zest_Company_Project.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/create-admin")
    public String createAdmin(@RequestBody RegisterRequest request){

        User user = new User();

        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_ADMIN);

        userRepository.save(user);

        return "Admin created successfully";
    }

    @GetMapping("/dashboard")
    public String adminDashboard(){
        return "Welcome Admin";
    }
}
