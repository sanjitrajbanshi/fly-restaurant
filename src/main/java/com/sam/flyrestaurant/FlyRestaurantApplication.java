package com.sam.flyrestaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FlyRestaurantApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlyRestaurantApplication.class, args);
        System.out.println("i ma java");
        //User myusr= new User("Jhon","password123");
       // System.out.println(myusr.getUsername());
    }

}
