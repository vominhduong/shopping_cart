package com.example.Shop.Repository;

import com.example.Shop.entity.product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface imageRepository extends JpaRepository<com.example.Shop.entity.image,Long> {
    product findProductById(Long idProduction);
}
