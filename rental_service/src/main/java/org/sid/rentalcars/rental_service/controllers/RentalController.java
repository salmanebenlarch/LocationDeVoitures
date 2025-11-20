package org.sid.rentalcars.rental_service.controllers;


import org.sid.rentalcars.rental_service.dto.CreateRentalRequest;
import org.sid.rentalcars.rental_service.dto.RentalResponse;
import org.sid.rentalcars.rental_service.feign.CarClient;
import org.sid.rentalcars.rental_service.services.RentalService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;
    private final CarClient carClient;

    public RentalController(RentalService rentalService, CarClient carClient) {
        this.rentalService = rentalService;
        this.carClient = carClient;
    }

    @PostMapping
    public RentalResponse create(@Valid @RequestBody CreateRentalRequest request) {
        return rentalService.createRental(request);
    }

    // Extension : taux d’occupation global
    @GetMapping("/occupation-rate")
    public double occupationRate() {
        long totalCars = carClient.getCarById(1L).getClass(); // (astuce : on va plutôt compter via une autre méthode)
        // simplification : on va récupérer le nombre de voitures en appelant l’endpoint REST
        // Comme Feign n'a pas de méthode, tu peux ajouter dans CarClient:
        // @GetMapping("/cars") List<CarDto> getAllCars();
        // et ici faire : int totalCars = carClient.getAllCars().size();
        return 0.0; // À compléter proprement si tu veux une vraie stat
    }
}
