package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Usuario;
import com.example.demo.model.UsuarioGrupo;

public interface UsuarioGrupoRepository extends JpaRepository<UsuarioGrupo, Long> {
    // Método para verificar la unicidad: si el usuario ya está en un grupo
    Optional<UsuarioGrupo> findByUsuario(Usuario usuario); 
}