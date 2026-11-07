package com.example.jpa01.model;

import jakarta.persistence.*;

import java.util.List;
// ORM(Object Relation Mapping)
@Entity
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Grade grade;
    @Embedded
    private Address address;
    @OneToMany(mappedBy = "hotel")
    private List<Review> reviews;
}
