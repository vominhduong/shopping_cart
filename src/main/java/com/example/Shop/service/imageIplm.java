package com.example.Shop.service;

import com.example.Shop.Dto.imageDto;
import com.example.Shop.Repository.imageRepository;
import com.example.Shop.entity.image;
import com.example.Shop.entity.product;
import com.example.Shop.exceptionHandler.ImageNotFoundException;
import com.example.Shop.form.image.imageUpdateForm;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;
import java.io.IOException;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
public class imageIplm {
    imageRepository imageRepository;
    ModelMapper modelMapper;
    private imageDto GetImageById(Long id){
        return imageRepository.findById(id)
                .map(image -> modelMapper.map(image, imageDto.class))
                .orElseThrow(()->new ImageNotFoundException("image not found"));
    }

    private List<imageDto> getAllImages(){
        return imageRepository.findAll()
                .stream()
                .map(image -> modelMapper.map(image, imageDto.class))
                .toList();
    }

    private void deleteImageById(Long id){
        if(!imageRepository.existsById(id)){
            throw new ImageNotFoundException("image not found");
        }
        imageRepository.deleteById(id);
    }

    private imageDto saveImage(imageUpdateForm form, Long idProduction){
        return null;
    }

    private imageDto updateImage( imageUpdateForm form, Long imageID){
        image image= imageRepository.findById(imageID)
                .orElseThrow(()->new ImageNotFoundException("image not found"));
        try{
            MultipartFile file= form.getFile();
            image.setFileName(file.getOriginalFilename());
            //image.setType(file.getContentType());
            image.setImage(new SerialBlob(file.getBytes()));
            imageRepository.save(image);
            return modelMapper.map(image, imageDto.class);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        }



    }









