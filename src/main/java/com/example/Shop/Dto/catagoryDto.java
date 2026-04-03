package com.example.Shop.Dto;

import com.example.Shop.entity.product;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class catagoryDto {
    private Long id;
    private String name;
    private List<product> products;
}
