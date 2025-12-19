package com.spring_core.standalone_collection_property_injection_using_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/standalone_collection_property_injection_using_xml/standalone_collection_property_injection_using_xml.xml");
        Collection collection = context.getBean("collection", Collection.class);

        System.out.println("_______________________________________________________________");
        System.out.println("List:- "+collection.getNames());
        System.out.println("Default List Class Name:- "+collection.getNames().getClass().getName());

        System.out.println("_______________________________________________________________");
        System.out.println("Set:- "+collection.getPhones());
        System.out.println("Default Set Class Name:- "+collection.getPhones().getClass().getName());

        System.out.println("_______________________________________________________________");
        System.out.println("Map:- "+collection.getCourseWithFeeStructure());
        System.out.println("Default Map Class Name:- "+collection.getCourseWithFeeStructure().getClass().getName());

        System.out.println("_______________________________________________________________");
        System.out.println("Properties:- "+collection.getProperties());
        System.out.println("Default Properties Class Name:- "+collection.getProperties().getClass().getName());
    }
}
