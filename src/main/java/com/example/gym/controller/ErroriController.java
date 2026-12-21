package com.example.gym.controller;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice(assignableTypes = {ClienteController.class, CorsoController.class})
public class ErroriController {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> erroreApplicativo(ResponseStatusException errore) {
        return ResponseEntity.status(errore.getStatusCode()).body(Map.of("errore", errore.getReason()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> erroreDati() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("errore", "Operazione non consentita dai vincoli del database"));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> richiestaNonValida() {
        return ResponseEntity.badRequest().body(Map.of("errore", "Dati della richiesta non validi"));
    }
}
