package com.spring_core.property_injection_reference_type_using_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/property_injection_reference_type_using_xml/property_injection_reference_type_using_xml.xml");

        System.out.println("_______________ Values defined Using Simple _______________");
        Student student = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student.getStudentId()+" "+"Student Name:-"+student.getStudentName());
        System.out.println("State:-"+student.getAddress().getState()+" "+"City:-"+student.getAddress().getCity());

        System.out.println("_______________ Values defined Using Attribute _______________");
        Student student2 = context.getBean("student2", Student.class);
        System.out.println("Student ID:-"+student2.getStudentId()+" "+"Student Name:-"+student2.getStudentName());
        System.out.println("State:-"+student2.getAddress().getState()+" "+"City:-"+student2.getAddress().getCity());

        System.out.println("_______________ Values defined Using P-Schema _______________");
        Student student3 = context.getBean("student3", Student.class);
        System.out.println("Student ID:-"+student3.getStudentId()+" "+"Student Name:-"+student3.getStudentName());
        System.out.println("State:-"+student3.getAddress().getState()+" "+"City:-"+student3.getAddress().getCity());
    }
}
