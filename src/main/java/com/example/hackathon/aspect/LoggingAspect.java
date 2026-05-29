package com.example.hackathon.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.hackathon.service.RoomService.createRoom(..)) || " +
            "execution(* com.example.hackathon.service.RoomService.updateRoom(..)) || " +
            "execution(* com.example.hackathon.service.RoomService.partialUpdateRoom(..))")
    public void logMethodName(JoinPoint joinPoint) {
        System.out.println("Method Name: " + joinPoint.getSignature().getName());
    }
}
