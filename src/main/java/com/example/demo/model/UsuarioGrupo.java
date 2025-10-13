package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioGrupo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación para mantener la unicidad de id_usuario
    @OneToOne
    @JoinColumn(name = "id_usuario", unique = true)
    private Usuario usuario; 

    @ManyToOne
    @JoinColumn(name = "id_grupo")
    private Grupo grupo;

    // Asignación de valor por defecto en Java, aunque la BD tiene CURRENT_TIMESTAMP
    private LocalDateTime fechaUnion = LocalDateTime.now(); 
}