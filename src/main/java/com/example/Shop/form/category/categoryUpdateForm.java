package com.example.Shop.form.category;

import com.example.Shop.entity.product;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

import java.util.List;

public class categoryUpdateForm {
    private Long id;
    private String name;
    private List<product> products;
}
