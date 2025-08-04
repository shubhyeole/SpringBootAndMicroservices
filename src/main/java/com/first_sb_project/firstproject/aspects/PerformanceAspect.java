package com.first_sb_project.firstproject.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Aspect
@Component
public class PerformanceAspect {
    @Around("execution(* com.first_sb_project.firstproject.controller.*.*(..))")
    public Object executionTimeCalcultor(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long curr_mili_secs=System.currentTimeMillis();
        Object result =proceedingJoinPoint.proceed();
        long final_mili_secs=System.currentTimeMillis();
        System.out.println("Final time taken by the"+proceedingJoinPoint.getSignature().getName()+" is :"+(final_mili_secs-curr_mili_secs));
        return result;
    }
}
