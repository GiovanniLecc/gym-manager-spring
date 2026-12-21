package com.example.gym.model;

import java.time.LocalDate;

public record ClienteDati(Integer id, String nome, String cognome, String email,
                          Integer corsoId, String corsoNome, LocalDate scadenzaAbbonamento) {

    public static ClienteDati da(Cliente cliente) {
        Corso corso = cliente.getCorso();
        return new ClienteDati(cliente.getId(), cliente.getNome(), cliente.getCognome(),
                cliente.getEmail(), corso.getId(), corso.getNome(), cliente.getScadenzaAbbonamento());
    }
}
