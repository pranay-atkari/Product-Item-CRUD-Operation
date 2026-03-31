package com.Zest_Company_Project.Global_Exception_Handler;

public class InvalidPasswordException extends RuntimeException {

    public InvalidPasswordException(String message){
        super(message);
    }
}
