package com.example.Shop.Repository;

import com.example.Shop.entity.catagory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface catagoryRepository extends JpaRepository<com.example.Shop.entity.catagory,Long> {
    catagory findByName(String name);

}
