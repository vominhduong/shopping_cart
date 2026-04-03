package com.example.Shop.service;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException (String catagoryNotFound) {
        super(catagoryNotFound);
    }
}
