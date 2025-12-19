package com.spring_core.SpEL;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class Test {
    public static void main(String[] args) {
       ApplicationContext context= new AnnotationConfigApplicationContext(JavaConfig.class);
        DemoSpEL demoSpEL = context.getBean("DemoSpEL", DemoSpEL.class);
        System.out.println("Static Method Using SpEL:- "+demoSpEL.getNo1());
        System.out.println("Static Variable Using SpEL:- "+demoSpEL.getNo2());
        System.out.println("Object Using SpEL:- "+demoSpEL.getName());
        System.out.println("Operation Using SpEL:- "+demoSpEL.getNo3());
        System.out.println("Boolean Using SpEL:- "+demoSpEL.getNo4());

        SpelExpressionParser spelExpressionParser=new SpelExpressionParser();
        Expression expression = spelExpressionParser.parseExpression("10*10");
        System.out.println("Get Value Using SpelExpressionParser API:- "+expression.getValue());
    }
}
