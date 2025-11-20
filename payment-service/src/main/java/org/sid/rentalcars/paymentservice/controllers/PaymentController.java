package org.sid.rentalcars.paymentservice.controllers;


import org.sid.rentalcars.paymentservice.entities.PaymentRequest;
import org.sid.rentalcars.paymentservice.entities.PaymentResponse;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping
    public PaymentResponse pay(@RequestBody PaymentRequest request) {
        // Simulation très simple : tout paiement > 0 est accepté
        if (request.getAmount() == null || request.getAmount() <= 0) {
            return new PaymentResponse(false, null, "Montant invalide");
        }

        String txId = UUID.randomUUID().toString();
        return new PaymentResponse(true, txId,
                "Paiement accepté pour " + request.getAmount() + " " + request.getCurrency());
    }
}
