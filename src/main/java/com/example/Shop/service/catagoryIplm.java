package com.example.Shop.service;

import com.example.Shop.Dto.catagoryDto;
import com.example.Shop.Repository.catagoryRepository;
import com.example.Shop.entity.catagory;
import com.example.Shop.exceptionHandler.ResourceNotFoundException;
import com.example.Shop.form.category.CategoryCreateForm;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;

@AllArgsConstructor
public class catagoryIplm implements catagoryService {
    catagoryRepository catagoryRepository;
    ModelMapper modelMapper;
    @Override
    public catagoryDto GetCatagoryById(Long id){
        catagory catagory= catagoryRepository.findById(id).orElseThrow(()->new RuntimeException("catagory not found"));
        return modelMapper.map(catagory, catagoryDto.class);
    }
    @Override
    public catagoryDto getCatagoryByName(String name){
        catagory catagory= catagoryRepository.findByName(name);
        if(catagory==null){
            throw new ResourceNotFoundException("catagory not found");
        }
        return modelMapper.map(catagory, catagoryDto.class);
    }
    @Override
    public catagoryDto createCatagory(CategoryCreateForm catagory){
        catagory catagory1=modelMapper.map(catagory,catagory.class);
        catagoryRepository.save(catagory1);
        return modelMapper.map(catagory1,catagoryDto.class);
    }
    @Override
    public catagoryDto updateCatagory(Long id, catagoryRepository catagory){
        catagory existCatagory=catagoryRepository.findById(id).orElseThrow(()->new RuntimeException("catagory not found"));
        modelMapper.map(catagory, existCatagory.getClass());
        catagoryRepository.save(existCatagory);
        return modelMapper.map(catagory,catagoryDto.class);
    }
    @Override
    public void deleteCatagory(Long id){
        catagoryRepository.deleteById(id);

        }

}
