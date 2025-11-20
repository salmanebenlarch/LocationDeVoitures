package org.sid.rentalcars.rental_service.services;


import org.sid.rentalcars.rental_service.dto.*;
import org.sid.rentalcars.rental_service.entities.Customer;
import org.sid.rentalcars.rental_service.entities.Rental;
import org.sid.rentalcars.rental_service.enums.RentalStatus;
import org.sid.rentalcars.rental_service.feign.CarClient;
import org.sid.rentalcars.rental_service.repositories.CustomerRepository;
import org.sid.rentalcars.rental_service.repositories.RentalRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.temporal.ChronoUnit;

@Service
public class RentalService {

    private final CustomerRepository customerRepository;
    private final RentalRepository rentalRepository;
    private final CarClient carClient;
    private final WebClient webClient;

    public RentalService(CustomerRepository customerRepository,
                         RentalRepository rentalRepository,
                         CarClient carClient,
                         WebClient webClient) {
        this.customerRepository = customerRepository;
        this.rentalRepository = rentalRepository;
        this.carClient = carClient;
        this.webClient = webClient;
    }

    public RentalResponse createRental(CreateRentalRequest request) {
        // 1. Récupérer la voiture
        CarDto car = carClient.getCarById(request.getCarId());
        if (!car.isAvailable()) {
            throw new RuntimeException("Voiture non disponible");
        }

        // 2. Calcul du prix
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (days <= 0) throw new RuntimeException("Dates invalides");
        double total = days * car.getPricePerDay();

        // 3. Gérer le client
        Customer customer = customerRepository
                .findByEmail(request.getCustomerEmail())
                .orElseGet(() -> customerRepository.save(
                        new Customer(null, request.getCustomerName(), request.getCustomerEmail())
                ));

        // 4. Appel du service de paiement via WebClient
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setAmount(total);
        paymentRequest.setCurrency("EUR");
        paymentRequest.setCardNumber(request.getCardNumber());

        PaymentResponse paymentResponse = webClient.post()
                .uri("/payments")
                .bodyValue(paymentRequest)
                .retrieve()
                .bodyToMono(PaymentResponse.class)
                .block(); // pour l’exemple (synchrone)

        if (paymentResponse == null || !paymentResponse.isSuccess()) {
            throw new RuntimeException("Paiement refusé");
        }

        // 5. Créer la location
        Rental rental = new Rental();
        rental.setCarId(car.getId());
        rental.setCustomer(customer);
        rental.setStartDate(request.getStartDate());
        rental.setEndDate(request.getEndDate());
        rental.setStatus(RentalStatus.CONFIRMED);
        rental.setTotalPrice(total);
        rental.setPaymentStatus("SUCCESS");
        rental.setPaymentTransactionId(paymentResponse.getTransactionId());

        rental = rentalRepository.save(rental);

        // 6. Marquer la voiture comme non disponible
        carClient.updateAvailability(car.getId(), false);

        // 7. Mapper vers la réponse
        RentalResponse resp = new RentalResponse();
        resp.setId(rental.getId());
        resp.setCarId(rental.getCarId());
        resp.setCustomerName(customer.getName());
        resp.setCustomerEmail(customer.getEmail());
        resp.setStartDate(rental.getStartDate());
        resp.setEndDate(rental.getEndDate());
        resp.setStatus(rental.getStatus().name());
        resp.setTotalPrice(rental.getTotalPrice());
        resp.setPaymentStatus(rental.getPaymentStatus());
        resp.setPaymentTransactionId(rental.getPaymentTransactionId());
        return resp;
    }

    public double computeOccupationRate(long totalCars) {
        long activeRentals = rentalRepository.count();
        if (totalCars == 0) return 0.0;
        return (double) activeRentals / totalCars;
    }
}
