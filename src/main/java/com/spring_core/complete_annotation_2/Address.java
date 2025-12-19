package com.spring_core.complete_annotation_2;

import org.springframework.beans.factory.annotation.Value;

public class Address {
    @Value("Maharshtra")
    private String state;
    @Value("Nashik")
    private String city;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address{" +
                "state='" + state + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
