package com.spring_core.complete_annotation_using_constructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class Student {
    @Value("01")
    private String studentId;
    @Value("Ahilyaa")
    private String studentName;
    @Autowired
    private Address address;

    public Student() {
    }

    public Student(String studentId, String studentName, Address address) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", address=" + address +
                '}';
    }
}
