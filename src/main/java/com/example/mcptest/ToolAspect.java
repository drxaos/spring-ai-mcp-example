package com.example.mcptest;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class ToolAspect {
    @Pointcut("execution(public * com.example.mcptest.ToolService+.*(..))")
    public void tools() {
    }

    @Around("tools()")
    public Object handleException(ProceedingJoinPoint pjp) {
        String className = pjp.getSignature().getDeclaringTypeName();
        String methodName = pjp.getSignature().getName();
        Object[] args = pjp.getArgs();
        try {
            log.info("Tool call {}.{}({})", className, methodName, Arrays.toString(args));
            return pjp.proceed();
        } catch (Throwable ex) {
            log.error("Exception at {}.{}({})", className, methodName, Arrays.toString(args), ex);
            throw new RuntimeException("TOOL ERROR: " + ex.getMessage());
        }
    }
}
