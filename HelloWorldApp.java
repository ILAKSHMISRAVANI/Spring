package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.training.springcore.model.HelloWorld;

/**
* Author : Indraganti.Sravani
* Date : Sep 26, 2025
* Time : 2:59:35 PM
* Project : spring-core
* //Spring App using XML Configuration demonstrating DI
*/

public class HelloWorldApp 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("HelloWorldConfig.xml");
        
        HelloWorld obj=(HelloWorld) context.getBean("hw1");
        System.out.println(obj.getMsg());
        
        HelloWorld obj1=(HelloWorld) context.getBean("hw2");
        System.out.println(obj1.getMsg());
        
        HelloWorld obj2=(HelloWorld) context.getBean("hw3");
        System.out.println(obj2.getMsg());
        
        
        ((ClassPathXmlApplicationContext) context).close();
    }
}
