package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
//@ImportResource("classpath:beans.xml")
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);

//        CoffeeMaker coffeeMaker = new CoffeeMaker();
//        coffeeMaker.setCoffeeMachine(new DripCoffeeMachine());
//        coffeeMaker.makeCoffee();
//
//        coffeeMaker.setCoffeeMachine(new EspressoMachine());
//        coffeeMaker.makeCoffee();
    }
}
