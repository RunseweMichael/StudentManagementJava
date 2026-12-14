package com.api.students.DependencyInjection;

import org.springframework.stereotype.Component;

@Component    // this tells Spring that the Engine class should be managed by Spring.
public class Engine {
    public void start(){
        System.out.println("The engine has started!");
    }

}
