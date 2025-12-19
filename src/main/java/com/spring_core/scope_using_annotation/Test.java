package com.spring_core.scope_using_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/scope_using_annotation/scope_using_annotation.xml");

        System.out.println("_______________ Values defined Using Simple _______________");
        Student student = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student.getStudentId()+" "+"Student Name:-"+student.getStudentName());

        Student student2 = context.getBean("student", Student.class);
        System.out.println("Student ID:-"+student2.getStudentId()+" "+"Student Name:-"+student2.getStudentName());

        System.out.println("For Scope Singleton or ProtoType:- ");
        // By Default Singleton Scope enable
        // Manually need to configure Prototype Scope
        // request from HttpRequest & session from HttpSession for WebApplication
        // globalsession for Portlet Application
        System.out.println("Hash Code of student object:- "+student.hashCode());
        System.out.println("Hash Code of student2 object:- "+student2.hashCode());
    }
}
