package com.example.gym.service;

import java.util.List;

public interface InterfacciaService<T> {

    List<T> findAll();

    T save(T dati);

    T update(int id, T dati);

    void delete(int id);
}
