package com.spring_core.complete_annotation_using_constructor;

import org.springframework.beans.factory.annotation.Value;

public class Address {
    @Value("Maharshtra")
    private String state;
    @Value("Ratnagiri")
    private String city;

    public Address() {
    }

    public Address(String state, String city) {
        this.state = state;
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
