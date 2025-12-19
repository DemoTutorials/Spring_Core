package com.spring_core.life_cycle_method_using_xml;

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

    public void init(){
        System.out.println("Init Method Call.....");
    }

    public void destroy(){
        System.out.println("Destroy Method Call.....");
    }

    public void initialize(){
        System.out.println("initialize Method Call.....");
    }

    public void stop(){
        System.out.println("stop Method Call.....");
    }


    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                '}';
    }
}
