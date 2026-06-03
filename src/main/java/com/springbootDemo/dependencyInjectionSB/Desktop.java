package com.springbootDemo.dependencyInjectionSB;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // Useful when multiple classes implement the same interface and you want to have a preference for one class
public class Desktop implements Computer{
    @Override
    public void compile(){
        System.out.println("Compiling in desktop");
    }
}
