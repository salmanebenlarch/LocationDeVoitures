package org.sid.rentalcars.rental_service.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class RentalResponse {
    private Long id;
    private Long carId;
    private String customerName;
    private String customerEmail;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private Double totalPrice;
    private String paymentStatus;
    private String paymentTransactionId;
}
