package com.example.Demo_eccezioni_rest.controller;

import com.example.Demo_eccezioni_rest.exception.NotEnoughMoneyException;
import com.example.Demo_eccezioni_rest.model.ErrorDetails;
import com.example.Demo_eccezioni_rest.model.PaymentDetails;
import com.example.Demo_eccezioni_rest.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    private static Logger logger = Logger.getLogger(PaymentController.class.getName());

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payment")
    public ResponseEntity<PaymentDetails> makePayment() {
        PaymentDetails details = paymentService.processPayment();
        return ResponseEntity.ok(details);
    }

    @GetMapping("/paymentPayPal")
    public ResponseEntity<PaymentDetails> makePaymentPayPal() {
        PaymentDetails details = paymentService.processPaymentPayPal();
        return ResponseEntity.ok(details);
    }

    @GetMapping("/paymentEMV") // L'endpoint accetta un json di tipo PaymentDetails nel body della richiesta
    public ResponseEntity<PaymentDetails> makePaymentEMV(@RequestBody PaymentDetails paymentDetails) {
        double amount = paymentDetails.getAmount(); // Estrapolo l'amount dal json
        logger.info("Ricevuto pagamento: €" + amount);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(paymentDetails);
    }
}
