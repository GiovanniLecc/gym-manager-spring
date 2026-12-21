package com.example.gym.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.gym.model.Cliente;
import com.example.gym.model.ClienteDati;
import com.example.gym.model.Corso;
import com.example.gym.repository.ClienteRepository;

@Service
public class ClienteService implements InterfacciaService<ClienteDati> {

    private final ClienteRepository repository;
    private final CorsoService corsoService;

    public ClienteService(ClienteRepository repository, CorsoService corsoService) {
        this.repository = repository;
        this.corsoService = corsoService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDati> findAll() {
        return repository.findAll().stream().map(ClienteDati::da).toList();
    }

    @Override
    @Transactional
    public ClienteDati save(ClienteDati dati) {
        verificaDati(dati);
        Corso corso = corsoService.trovaPerModifica(dati.corsoId(), "Corso non trovato");
        occupaPosto(corso, "Il corso è al completo");

        Cliente cliente = new Cliente();
        copiaDati(dati, cliente, corso);
        return ClienteDati.da(repository.save(cliente));
    }

    @Override
    @Transactional
    public ClienteDati update(int id, ClienteDati dati) {
        verificaDati(dati);
        Cliente cliente = trovaCliente(id);
        int vecchioId = cliente.getCorso().getId();
        int nuovoId = dati.corsoId();

        Corso corso = cliente.getCorso();
        if (vecchioId != nuovoId) {
            //Blocchiamo i corsi in ordine di ID per le modifiche concorrenti
            Corso primo = corsoService.trovaPerModifica(Math.min(vecchioId, nuovoId),
                    vecchioId < nuovoId ? "Vecchio corso non trovato" : "Nuovo corso non trovato");
            Corso secondo = corsoService.trovaPerModifica(Math.max(vecchioId, nuovoId),
                    vecchioId > nuovoId ? "Vecchio corso non trovato" : "Nuovo corso non trovato");
            Corso vecchio = vecchioId < nuovoId ? primo : secondo;
            corso = vecchioId < nuovoId ? secondo : primo;

            occupaPosto(corso, "Il nuovo corso è al completo");
            vecchio.setPostiDisponibili(vecchio.getPostiDisponibili() + 1);
        }

        copiaDati(dati, cliente, corso);
        return ClienteDati.da(cliente);
    }

    @Override
    @Transactional
    public void delete(int id) {
        Cliente cliente = trovaCliente(id);
        Corso corso = corsoService.trovaPerModifica(cliente.getCorso().getId(),
                "Corso associato non trovato");
        repository.delete(cliente);
        corso.setPostiDisponibili(corso.getPostiDisponibili() + 1);
    }

    private Cliente trovaCliente(int id) {
        return repository.trovaPerModifica(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente non trovato"));
    }

    private void occupaPosto(Corso corso, String errore) {
        if (corso.getPostiDisponibili() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, errore);
        }
        corso.setPostiDisponibili(corso.getPostiDisponibili() - 1);
    }

    private void verificaDati(ClienteDati dati) {
        if (dati.nome() == null || dati.cognome() == null || dati.email() == null
                || dati.corsoId() == null || dati.scadenzaAbbonamento() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dati del cliente non validi");
        }
    }

    private void copiaDati(ClienteDati dati, Cliente cliente, Corso corso) {
        cliente.setNome(dati.nome());
        cliente.setCognome(dati.cognome());
        cliente.setEmail(dati.email());
        cliente.setCorso(corso);
        cliente.setScadenzaAbbonamento(dati.scadenzaAbbonamento());
    }
}
