/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aspect;

import java.lang.reflect.Method;
import org.springframework.aop.MethodBeforeAdvice;

public class LoggingAspect implements MethodBeforeAdvice {

    @Override
    public void before(Method method, Object[] args, Object target) throws Throwable {
        System.out.println("======================================");
        System.out.println("[AOP LOG] Method yang dipanggil : " + method.getName());
        System.out.println("[AOP LOG] Target class          : " + target.getClass().getSimpleName());
        System.out.println("======================================");
    }
}
