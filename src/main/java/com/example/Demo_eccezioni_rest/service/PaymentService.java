package com.example.Demo_eccezioni_rest.service;

import com.example.Demo_eccezioni_rest.exception.NotEnoughMoneyException;
import com.example.Demo_eccezioni_rest.model.PaymentDetails;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentDetails processPayment() {
        // Simuliamo che sul conto non ci siano abbastanza soldi per effettuare il pagamento
        throw new NotEnoughMoneyException();
    }

    public PaymentDetails processPaymentPayPal() {
        // Simuliamo un errore
        int i = 10/0;
        return null;
    }
}
