package com.Zest_Company_Project.Global_Exception_Handler;

public class ItemNotFoundException extends RuntimeException {

    public ItemNotFoundException(String message) {
        super(message);
    }
}
