package com.Zest_Company_Project.Global_Exception_Handler;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message){
        super(message);
    }
}
