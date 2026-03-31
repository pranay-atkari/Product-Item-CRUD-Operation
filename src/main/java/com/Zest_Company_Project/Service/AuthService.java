package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.AuthRequest;
import com.Zest_Company_Project.DTO.AuthResponse;
import com.Zest_Company_Project.DTO.RegisterRequest;
import com.Zest_Company_Project.Entity.RefreshToken;
import com.Zest_Company_Project.Entity.User;
import com.Zest_Company_Project.Enum.Role;
import com.Zest_Company_Project.Global_Exception_Handler.InvalidPasswordException;
import com.Zest_Company_Project.Global_Exception_Handler.UserNotFoundException;
import com.Zest_Company_Project.Repository.UserRepository;
import com.Zest_Company_Project.SecurityConfig.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;

    // Register User
    public String register(RegisterRequest request){
        log.debug("Registering new user: {}", request.getUsername());

        User user = new User();

        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);

        log.debug("User saved successfully: {}", request.getUsername());
        return "User registered successfully";
    }

    // Login User
    public AuthResponse login(AuthRequest request){
        log.debug("Login attempt for username: {}", request.getUsername());

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            log.debug("Invalid password attempt for user: {}", request.getUsername());
            throw new InvalidPasswordException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole().name()
        );

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        log.debug("JWT token generated for user: {}", user.getUsername());

        AuthResponse response = new AuthResponse();

        response.setAccessToken(token);
        response.setRefreshToken(refreshToken.getToken());
        response.setRole(user.getRole().name());

        return response;
    }
}