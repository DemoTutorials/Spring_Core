package com.spring_core.standalone_collection_construction_injection_using_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("com/spring_core/standalone_collection_construction_injection_using_xml/standalone_collection_construction_injection_using_xml.xml");
        Collection collection = context.getBean("collection", Collection.class);

        System.out.println("_______________________________________________________________");
        System.out.println("Collection Details:- "+collection);
    }
}
