package com.example.Shop.service;

import com.example.Shop.Dto.productDto;
import com.example.Shop.form.product.productAddForm;

import java.util.List;

public interface productService {
    productDto addproduct(productAddForm form, String catagoryName);

    productDto updateproduct(Long id, productAddForm form, String catagoryName);

    productDto getproductById(Long id);

    productDto deleteproductById(Long id);

    List<productDto> getAllproduct();

    List<productDto> getproductBycatagory(String catagory1);

    List<productDto> getProductByBrand(String brand);

    List<productDto> getProductByCategoryAndBrand(String catagory1, String brand);

    List<productDto> getProductByName(String name);

    List<productDto> getProductBYBranchAndName(String brand, String name);

    long countProductByBrandAndName(String brand, String name);
}
