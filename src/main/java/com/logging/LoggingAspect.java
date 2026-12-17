package com.logging;
import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
@Aspect
@Component
public class LoggingAspect {
    
@Before("execution(* com.service.*.*(..))")
public void logBefore(JoinPoint joinPoint) {
    System.out.println("Executing method: " + joinPoint.getSignature().getName());
    System.out.println("Arguments: " + Arrays.toString(joinPoint.getArgs()));
}

@AfterReturning(pointcut = "execution(* com.service.*.*(..))", returning = "result")
public void logAfterReturning(JoinPoint joinPoint, Object result) {
    System.out.println("Method executed: " + joinPoint.getSignature().getName());
    System.out.println("Result: " + result);
}

@AfterThrowing(pointcut = "execution(* com.service.*.*(..))", throwing = "error")
public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
    System.out.println("Method executed: " + joinPoint.getSignature().getName());
    System.out.println("Error: " + error.getMessage());
}
}