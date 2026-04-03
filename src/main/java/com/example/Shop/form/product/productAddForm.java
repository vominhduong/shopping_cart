package com.example.Shop.form.product;

import com.example.Shop.entity.catagory;
import com.example.Shop.entity.image;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class productAddForm {
    private String name;
    private String brand;
    private String description;
    private BigDecimal price;
}
