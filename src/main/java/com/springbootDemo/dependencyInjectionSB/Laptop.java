package com.springbootDemo.dependencyInjectionSB;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer{
    @Override
    public void compile(){
        System.out.println("Compiling in laptop");
    }
}
