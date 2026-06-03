package com.springbootDemo.dependencyInjectionSB;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component // Spring creates this class object automatically and stores it in the Spring container.
public class Dev { // This is managed bean - managed by spring

    @Autowired // Spring, give me the Engine object from your container. This is Field injection.
    private Computer computer;

//    // Custructor injection. Writing @AutoWired here is optional.
//    public Dev(Laptop laptop){
//        this.computer = laptop;
//    }


    public void build(){
        computer.compile();
    }
}
