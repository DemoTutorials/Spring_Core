package com.spring_core.life_cycle_method_using_annotation;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Student {
    private String studentId;
    private String studentName;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        System.out.println("Setter Injection Call.....");
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        System.out.println("Setter Injection Call.....");
        this.studentName = studentName;
    }

    @PostConstruct
    public void init(){
        System.out.println("Init Method Call.....");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("Destroy Method Call.....");
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                '}';
    }

}
