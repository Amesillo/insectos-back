package com.postgres.insectos_crud.repository;

import com.postgres.insectos_crud.models.Insecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsectoRepository extends JpaRepository<Insecto, Long> {
    // Al extender de JpaRepository, Spring Boot ya nos regala todos los 
    // métodos básicos como save(), findAll(), findById(), deleteById()
    // sin que tengamos que escribir ni una sola línea de SQL.
}