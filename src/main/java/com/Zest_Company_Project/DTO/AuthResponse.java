package com.Zest_Company_Project.DTO;

import lombok.Data;

@Data
public class AuthResponse {

    private String accessToken;

    private String refreshToken;

    private String role;

}
