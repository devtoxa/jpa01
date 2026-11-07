package com.example.jpa01.model;

import jakarta.persistence.*;

import java.util.Date;


/* Entity :  */
@Entity
@Table(name = "hotel_review")
public class Review {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private int rete;
    private String comment;
    private Date ratingDate;
    @JoinColumn(name ="hotel_id")
    @ManyToOne
    private Hotel hotel;
}
