package com.spring_core.SpEL;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.spring_core.SpEL"})
public class JavaConfig {

    @Bean("DemoSpEL") // Bean name 'DemoSpEL' which is passed to the context.getBean Method , By Default Bean name is 'getDemoSpEL' name
    public DemoSpEL getDemoSpEL(){
        return new DemoSpEL();
    }
}
