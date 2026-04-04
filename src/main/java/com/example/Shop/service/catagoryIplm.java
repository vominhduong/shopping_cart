package com.example.Shop.service;

import com.example.Shop.Dto.catagoryDto;
import com.example.Shop.Repository.catagoryRepository;
import com.example.Shop.entity.catagory;
import com.example.Shop.exceptionHandler.ResourceNotFoundException;
import com.example.Shop.form.category.CategoryCreateForm;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;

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
    catagoryDto createCatagory(CategoryCreateForm catagory){
        catagory catagory1=modelMapper.map(catagory,catagory.class);
        catagoryRepository.save(catagory1);
        return modelMapper.map(catagory1,catagoryDto.class);
    }
    catagoryDto updateCatagory(Long id, catagoryRepository catagory){
        catagory existCatagory=catagoryRepository.findById(id).orElseThrow(()->new RuntimeException("catagory not found"));
        modelMapper.map(catagory, existCatagory.getClass());
        catagoryRepository.save(existCatagory);
        return modelMapper.map(catagory,catagoryDto.class);
    }
    void deleteCatagory(Long id){
        catagoryRepository.deleteById(id);

        }

}
