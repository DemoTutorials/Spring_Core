package com.spring_core.construction_injection_reference_type_using_xml;

public class Student {
    private String studentId;
    private String studentName;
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
