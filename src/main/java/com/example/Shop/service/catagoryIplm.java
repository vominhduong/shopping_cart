package com.example.Shop.service;

import com.example.Shop.Dto.catagoryDto;
import com.example.Shop.Repository.catagoryRepository;
import com.example.Shop.entity.catagory;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;

import static ch.qos.logback.core.joran.spi.ConsoleTarget.findByName;

@AllArgsConstructor
public class catagoryIplm {
    catagoryRepository catagoryRepository;
    ModelMapper modelMapper;
    catagoryDto GetCatagoryById(Long  id){
        catagory catagory= catagoryRepository.findById(id).orElseThrow(()->new RuntimeException("catagory not found"));
        return modelMapper.map(catagory, catagoryDto.class);
    }
    catagoryDto getCatagoryByName(String name){
        catagory catagory= catagoryRepository.findByName(name);
        if(catagory==null){
            throw new ResourceNotFoundException("catagory not found");
        }
        return modelMapper.map(catagory, catagoryDto.class);
    }
    catagory createCatagory(catagory catagory){
        return null;
    }
    catagory updateCatagory(Long id, catagory catagory){
            return null;
    }
    void deleteCatagory(Long id){
        catagoryRepository.deleteById(id);

        }

}
