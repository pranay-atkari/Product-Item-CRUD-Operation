package com.Zest_Company_Project.Controller;

import com.Zest_Company_Project.DTO.AuthRequest;
import com.Zest_Company_Project.DTO.AuthResponse;
import com.Zest_Company_Project.DTO.RegisterRequest;
import com.Zest_Company_Project.Service.AuthService;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {


    private final AuthService authService;


    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){
        log.info("Register API called for username: {}", request.getUsername());
        return authService.register(request);
    }


    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request){
        log.info("Login API called for username: {}", request.getUsername());
        return authService.login(request);
    }
}
