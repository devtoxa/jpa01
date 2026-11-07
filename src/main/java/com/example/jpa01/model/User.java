package com.example.jpa01.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Date;
import java.util.List;
@Entity
public class User {
    @Id
    private String email;
    private String name;
    private Date createdDate;
    @OneToMany(mappedBy ="owner")
    private List<MembershipCard> card;
}
