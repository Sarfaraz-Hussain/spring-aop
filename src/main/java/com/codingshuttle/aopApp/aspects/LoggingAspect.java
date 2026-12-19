package com.codingshuttle.aopApp.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

//@Aspect
@Component
@Slf4j
public class LoggingAspect {
    // The pointcut tells the spring boot where to weav the advice or method
//    @Before("execution(* orderPackage(..))")
//    @Before("execution(* com.codingshuttle.aopApp.services.impl.*.orderPackage(..))")
    @Before("execution(* com.codingshuttle.aopApp.services.impl.*.*(..))")
    public void beforeOrderPackage(JoinPoint joinPoint) {
        log.info("Before called from logging aspect, {}", joinPoint.getKind());
        log.info("Before called from logging aspect, {}", joinPoint.getSignature());
    }

    @Before("within(com.codingshuttle.aopApp.services.impl.*)")
    public void beforeServiceImplCalls() {
        log.info("service imple calls");
    }

    @Before("myLoggingAndAopMethodsPointcut()")
    public void beforeTransactionalAnnotationCalls() {
        log.info("before MyLogging annotation calls");
    }

    @Pointcut("@annotation(com.codingshuttle.aopApp.aspects.MyLogging) && within(com.codingshuttle.aopApp.services.impl.*)")
    public void myLoggingAndAopMethodsPointcut(){

    }


}
