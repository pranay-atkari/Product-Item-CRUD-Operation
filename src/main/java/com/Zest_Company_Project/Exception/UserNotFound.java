package com.Zest_Company_Project.Exception;

import org.springframework.data.jpa.repository.JpaRepository;

public class UserNotFound extends RuntimeException {
    public UserNotFound(String message)
    {
        super(message);
    }
}
