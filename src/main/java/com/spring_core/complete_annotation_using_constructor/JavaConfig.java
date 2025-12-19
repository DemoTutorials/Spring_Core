package com.spring_core.complete_annotation_using_constructor;//package com.spring_core.autowire_property_injection_reference_type_using_annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.spring_core.complete_annotation_using_constructor"})
public class JavaConfig {

    @Bean
    public Address getAddress(){
        return new Address();
    }

    @Bean("stud") // Bean name 'stud' which is passed to the context.getBean Method , By Default Bean name is 'getStudent' name
    public Student getstudent(){
        return new Student();
    }
}
