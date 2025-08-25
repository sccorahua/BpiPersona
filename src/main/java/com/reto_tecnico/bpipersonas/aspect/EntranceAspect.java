package com.reto_tecnico.bpipersonas.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class EntranceAspect {

    @Before("execution(* com.reto_tecnico.bpipersonas.controller.*.*(..))")
    public void before(JoinPoint joinPoint) {
        log.info("[BEFORE] Method {} con args {}", joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    @AfterReturning(pointcut = "execution(* com.reto_tecnico.bpipersonas.controller.*.*(..))", returning = "result")
    public void afterReturning(JoinPoint joinPoint, Object result) {
        log.info("[AFTER] Method {} con result {}", joinPoint.getSignature().getName(), result);
    }

    @AfterThrowing(pointcut = "execution(* com.reto_tecnico.bpipersonas.controller.*.*(..))", throwing = "ex")
    public void afterThrowing(JoinPoint joinPoint, Exception ex) {
        log.error("[EXCEPTION] Method {} con error {}", joinPoint.getSignature().getName(), ex);
    }

}
