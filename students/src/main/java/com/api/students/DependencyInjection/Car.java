package com.api.students.DependencyInjection;


import org.springframework.stereotype.Component;

@Component
public class Car {

    Engine engine;

    public Car(Engine engine){
        this.engine = engine;
    }

    public void drive(){
        engine.start();
        System.out.println("The engine has started and the car is moving. ");
    }
}
