package com.example.gym.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.gym.model.Corso;
import com.example.gym.repository.CorsoRepository;

@Service
public class CorsoService implements InterfacciaService<Corso> {

    private final CorsoRepository repository;

    public CorsoService(CorsoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Corso> findAll() {
        return repository.findAll();
    }

    @Override
    public Corso save(Corso dati) {
        Corso corso = new Corso();
        copiaDati(dati, corso);
        return repository.save(corso);
    }

    @Override
    @Transactional
    public Corso update(int id, Corso dati) {
        Corso corso = trovaPerModifica(id, "Corso non trovato");
        copiaDati(dati, corso);
        return corso;
    }

    @Override
    @Transactional
    public void delete(int id) {
        repository.delete(trovaPerModifica(id, "Corso non trovato"));
    }

    Corso trovaPerModifica(int id, String errore) {
        return repository.trovaPerModifica(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, errore));
    }

    private void copiaDati(Corso dati, Corso corso) {
        if (dati.getNome() == null || dati.getGiorno() == null || dati.getOrario() == null
                || dati.getPostiDisponibili() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dati del corso non validi");
        }

        corso.setNome(dati.getNome());
        corso.setGiorno(dati.getGiorno());
        corso.setOrario(dati.getOrario());
        corso.setPostiDisponibili(dati.getPostiDisponibili());
    }
}
