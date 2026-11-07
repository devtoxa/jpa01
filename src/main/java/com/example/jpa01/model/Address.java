package com.example.jpa01.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String zipcode;
    private String address1;
    private String address2;

}
