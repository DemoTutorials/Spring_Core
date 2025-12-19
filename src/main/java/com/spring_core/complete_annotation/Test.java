package com.spring_core.complete_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
    public static void main(String[] args) {
       ApplicationContext context= new AnnotationConfigApplicationContext(JavaConfig.class);
        Student student = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student.getStudentId()+" "+"Student Name:-"+student.getStudentName());
        System.out.println("State:-"+student.getAddress().getState()+" "+"City:-"+student.getAddress().getCity());
    }
}
