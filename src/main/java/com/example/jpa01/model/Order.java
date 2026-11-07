package com.example.jpa01.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderid;
    private String note;
    private String ordername;
    private int price;
    @JoinColumn
    @ManyToOne
    private User2 user;
}
