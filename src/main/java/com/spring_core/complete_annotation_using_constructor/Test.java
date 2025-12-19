package com.spring_core.complete_annotation_using_constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
    public static void main(String[] args) {
       ApplicationContext context= new AnnotationConfigApplicationContext(JavaConfig.class);
        Student student = context.getBean("stud", Student.class);
        System.out.println("Student Details:- "+student);
    }
}
