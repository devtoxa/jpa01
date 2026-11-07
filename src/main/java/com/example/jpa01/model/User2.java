package com.example.jpa01.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tbl_user")
public class User2 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userid;
    private String address;
    private String nickname;
    private String username;
    @OneToMany(mappedBy = "user")
    private List<Order> orders;
}
