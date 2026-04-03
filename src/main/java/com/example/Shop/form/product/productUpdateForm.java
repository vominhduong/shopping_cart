package com.example.Shop.form.product;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class productUpdateForm {

    private String name;
    private String brand;
    private String description;
    private BigDecimal price;
}
