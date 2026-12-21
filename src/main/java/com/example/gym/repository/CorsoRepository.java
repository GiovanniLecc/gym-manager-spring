package com.example.gym.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.gym.model.Corso;
import jakarta.persistence.LockModeType;

public interface CorsoRepository extends JpaRepository<Corso, Integer> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select x from Corso x where x.id = :id")
    Optional<Corso> trovaPerModifica(@Param("id") int id);
}
