package com.example.jpa01.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Date;
@Entity
public class MembershipCard {
    @Id
    private String cardNumber;
    private Date expiryDat;
    private boolean enable;
    @JoinColumn(name="user_email")
    @ManyToOne
    private User owner;
}
