package org.sid.rentalcars.rental_service.dto;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateRentalRequest {

    @NotNull
    private Long carId;

    @NotNull
    private String customerName;

    @NotNull
    private String customerEmail;

    @NotNull @Future
    private LocalDate startDate;

    @NotNull @Future
    private LocalDate endDate;

    // mini fake "carte bancaire"
    private String cardNumber;
}
