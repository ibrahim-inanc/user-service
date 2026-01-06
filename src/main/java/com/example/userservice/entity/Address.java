package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "address")
@Data
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String city;
    private String district;
    private String street;


}
