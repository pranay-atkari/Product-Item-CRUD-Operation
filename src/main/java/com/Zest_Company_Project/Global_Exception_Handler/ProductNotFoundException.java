package com.Zest_Company_Project.Global_Exception_Handler;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}
