package com.example.Demo_eccezioni_rest.controller.advice;

import com.example.Demo_eccezioni_rest.exception.NotEnoughMoneyException;
import com.example.Demo_eccezioni_rest.model.ErrorDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Indica che questa classe reagisce a eccezioni che accadono sul controller.
// Si occupa di dare messaggi di errore in risposta
@RestControllerAdvice
public class ExceptionControllerAdvice {

    // Questo metodo scatta per eccezioni di tipo NotEnoughMoneyException che vengono lanciate
    // verso il controller e riempe il body della response con i dettagli dell'errore
    @ExceptionHandler(NotEnoughMoneyException.class)
    public ResponseEntity<ErrorDetails> notEnoughMoneyHandler() {
        System.err.println("NotEnoughMoneyException!");
        ErrorDetails details = new ErrorDetails();
        details.setMessage("Non ci sono abbastanza soldi...");
        return ResponseEntity.badRequest().body(details);
    }

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ErrorDetails> divideByZeroHandler() {
        System.err.println("ArithmeticException!");
        ErrorDetails details = new ErrorDetails();
        details.setMessage("Non puoi dividere per zero...");
        return ResponseEntity.badRequest().body(details);
    }
}
