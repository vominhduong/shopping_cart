package com.example.Shop.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@Table(name="catagories")
@NoArgsConstructor
@AllArgsConstructor
public class catagory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "catagory",cascade = CascadeType.ALL)
    private List<product> products;

    public catagory(String name) {
        this.name = name;
    }
}
