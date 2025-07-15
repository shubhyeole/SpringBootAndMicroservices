package org.example;

import core_concept.Car;
import core_concept.Engine;
import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.script.ScriptEngine;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
        Engine engine1 = context.getBean("engine", Engine.class);
        Car car=context.getBean("car" , Car.class);
        car.startCar();

    }
}
