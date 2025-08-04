package com.first_sb_project.firstproject.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AspectDemo {
    @Before("execution(* com.first_sb_project.firstproject.service.ProductService.*(..))")
    public void printLogInfo(JoinPoint joinPoint){
        System.out.println("Method Execution Started: "+joinPoint.getSignature().getName());
    }

    @After("execution(* com.first_sb_project.firstproject.service.ProductService.*(..))")
    public void printCompletionLog(JoinPoint joinPoint){
        System.out.println("Method Execution Complete: "+joinPoint.getSignature().getName());
    }


}
