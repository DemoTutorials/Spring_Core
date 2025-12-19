package com.spring_core.construction_injection_reference_type_using_xml;

public class Address {
    private String state;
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
