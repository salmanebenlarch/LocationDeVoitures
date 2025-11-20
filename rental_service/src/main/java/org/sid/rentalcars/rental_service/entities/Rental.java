package org.sid.rentalcars.rental_service.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.sid.rentalcars.rental_service.enums.RentalStatus;

import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Rental {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long carId;

    @ManyToOne
    private Customer customer;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private RentalStatus status;

    private Double totalPrice;

    private String paymentStatus;
    private String paymentTransactionId;
}

