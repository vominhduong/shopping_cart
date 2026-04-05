package com.example.Shop.exceptionHandler;

public class ImageNotFoundException extends RuntimeException{
    public ImageNotFoundException(String imageNotFound) {
        super(imageNotFound);
    }
}
