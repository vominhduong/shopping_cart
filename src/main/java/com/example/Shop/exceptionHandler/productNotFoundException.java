package com.example.Shop.exceptionHandler;

public class productNotFoundException extends RuntimeException{
    public productNotFoundException(String productNotFound) {
        super(productNotFound);

    }
}
