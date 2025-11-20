package org.sid.rentalcars.locationvoiture_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CarServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CarRepository carRepository) {
        return args -> {
            carRepository.save(new Car(null, "Peugeot", "208", "AA-123-BB", true, 40.0));
            carRepository.save(new Car(null, "Renault", "Clio", "BB-456-CC", true, 35.0));
            carRepository.save(new Car(null, "Toyota", "Yaris", "CC-789-DD", true, 45.0));
        };
    }
}
