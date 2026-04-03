package com.example.Shop.Dto;

import com.example.Shop.entity.catagory;
import com.example.Shop.entity.image;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class productDto {
    private Long id;
    private String name;
    private String brand;
    private String description;
    private BigDecimal price;
    private int inventory;
    private catagory catagory;
    private List<image> images;
}
