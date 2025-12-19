package com.spring_core.autowire_property_injection_reference_type_using_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
       ApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/autowire_property_injection_reference_type_using_annotation/autowire_property_injection_reference_type_using_annotation.xml");
        Student student = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student.getStudentId()+" "+"Student Name:-"+student.getStudentName());
        System.out.println("State:-"+student.getAddress().getState()+" "+"City:-"+student.getAddress().getCity());
    }
}
