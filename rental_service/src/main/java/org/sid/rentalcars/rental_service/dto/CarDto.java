package org.sid.rentalcars.rental_service.dto;


import lombok.Data;

@Data
public class CarDto {
    private Long id;
    private String brand;
    private String model;
    private String registrationNumber;
    private boolean available;
    private Double pricePerDay;
}
