package com.spring_core.life_cycle_method_using_annotation;

import org.springframework.context.annotation.CommonAnnotationBeanPostProcessor;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        AbstractApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/life_cycle_method_using_annotation/life_cycle_method_using_annotation.xml");
        context.registerShutdownHook(); // registerShutdownHook calling from AbstractApplicationContext for Destroy method Call
        System.out.println("_______________ Values defined Using Simple _______________");
        Student student = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student.getStudentId()+" "+"Student Name:-"+student.getStudentName());
    }
}
