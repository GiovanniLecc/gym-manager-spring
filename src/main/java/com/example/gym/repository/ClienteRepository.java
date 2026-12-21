package com.example.gym.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.gym.model.Cliente;
import jakarta.persistence.LockModeType;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select x from Cliente x where x.id = :id")
    Optional<Cliente> trovaPerModifica(@Param("id") int id);
}
