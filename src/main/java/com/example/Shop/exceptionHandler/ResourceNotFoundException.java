package com.example.Shop.exceptionHandler;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException (String catagoryNotFound) {
        super(catagoryNotFound);
    }
}
