package com.spring_core.SpEL;

import org.springframework.beans.factory.annotation.Value;

public class DemoSpEL {

    @Value("#{ T(java.lang.Math).sqrt(4) }") // static method
    private String no1;

    @Value("#{ T(java.lang.Math).PI }") // static variable
    private String no2;

    @Value("#{ new java.lang.String('Aniket Vaishampayan') }") // object
    private String name;

    @Value("#{ 10+100-20 }") // operation
    private String no3;

    @Value("#{ 10+100-20>500 }") // boolean
    private String no4;

    public String getNo1() {
        return no1;
    }

    public void setNo1(String no1) {
        this.no1 = no1;
    }

    public String getNo2() {
        return no2;
    }

    public void setNo2(String no2) {
        this.no2 = no2;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNo3() {
        return no3;
    }

    public void setNo3(String no3) {
        this.no3 = no3;
    }

    public String getNo4() {
        return no4;
    }

    public void setNo4(String no4) {
        this.no4 = no4;
    }

    @Override
    public String toString() {
        return "DemoSpEL{" +
                "no1='" + no1 + '\'' +
                ", no2='" + no2 + '\'' +
                ", name='" + name + '\'' +
                ", no3='" + no3 + '\'' +
                ", no4='" + no4 + '\'' +
                '}';
    }
}
