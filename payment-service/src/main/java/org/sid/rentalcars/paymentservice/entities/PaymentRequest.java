package org.sid.rentalcars.paymentservice.entities;


import lombok.Data;

@Data
public class PaymentRequest {
    private Double amount;
    private String currency;
    private String cardNumber; // juste pour la forme
}


