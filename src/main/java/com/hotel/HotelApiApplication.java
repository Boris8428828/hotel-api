package com.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.hotel")
public class HotelApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(HotelApiApplication.class, args);
    }
}