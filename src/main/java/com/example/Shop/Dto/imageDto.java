package com.example.Shop.Dto;

import com.example.Shop.entity.product;
import jakarta.persistence.*;

import java.sql.Blob;

public class imageDto {
    private Long id;
    private String fileName;
    private String fileType;
    private String downloadUrl;
}
