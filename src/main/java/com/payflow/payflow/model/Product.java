package com.payflow.payflow.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private double price;
    private String devise;
    @ManyToMany(mappedBy = "productList")
    private List<Order> orderList = new ArrayList<>();
    private boolean available;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
        this.devise = "CFA";
        this.available = false;
    }
}
