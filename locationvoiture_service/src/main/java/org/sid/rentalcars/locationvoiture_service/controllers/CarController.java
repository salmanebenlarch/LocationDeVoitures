package org.sid.rentalcars.locationvoiture_service.controllers;


import org.sid.rentalcars.locationvoiture_service.entities.Car;
import org.sid.rentalcars.locationvoiture_service.repositories.CarRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<Car> updateAvailability(@PathVariable Long id,
                                                  @RequestParam boolean available) {
        return carRepository.findById(id)
                .map(car -> {
                    car.setAvailable(available);
                    return ResponseEntity.ok(carRepository.save(car));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

