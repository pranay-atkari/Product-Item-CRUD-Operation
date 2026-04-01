package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.Configuration.AuthResponse;
import com.Zest_Company_Project.DTO.UserDTO;

public interface UserService
{
    public UserDTO newUser(UserDTO userDTO);

    public AuthResponse loginUser(String userName, String password);
}
