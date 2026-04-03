package com.example.Shop.Di;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class DiContainer {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
