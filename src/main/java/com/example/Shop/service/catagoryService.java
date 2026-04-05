package com.example.Shop.service;

import com.example.Shop.Dto.catagoryDto;
import com.example.Shop.Repository.catagoryRepository;
import com.example.Shop.form.category.CategoryCreateForm;

public interface catagoryService {
    catagoryDto GetCatagoryById(Long id);

    catagoryDto getCatagoryByName(String name);

    catagoryDto createCatagory(CategoryCreateForm catagory);

    catagoryDto updateCatagory(Long id, catagoryRepository catagory);

    void deleteCatagory(Long id);
}
