package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Grupo;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    // No se requiere lógica adicional por ahora
}