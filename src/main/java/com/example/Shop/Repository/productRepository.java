package com.example.Shop.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.Shop.entity.product;
import java.util.Arrays;
import java.util.List;

@Repository
public interface productRepository extends JpaRepository<com.example.Shop.entity.product,Long> {
    //@Query("select p from product p where catagory.name=?1")
    List<product> findByCatagoryName(String catagory1);

    List<product> findByBrand(String brand);

    List<product> findProductByCatagoryNameAndBrand(String catagory1, String brand);

    List<product> findProductByName(String name);

    List<product> findProductByCatagoryNameAndName(String name, String brand);
}