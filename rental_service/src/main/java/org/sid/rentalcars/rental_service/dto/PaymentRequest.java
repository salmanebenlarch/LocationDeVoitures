package org.sid.rentalcars.rental_service.dto;


import lombok.Data;

@Data
public class PaymentRequest {
    private Double amount;
    private String currency;
    private String cardNumber;
}

