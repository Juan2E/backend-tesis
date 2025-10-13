package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grupo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_grupo;

    private String nombre;
    private String descripcion;
    
    // Asignación de valor por defecto en Java, aunque la BD tiene CURRENT_TIMESTAMP
    private LocalDateTime fechaCreacion = LocalDateTime.now(); 

    @ManyToOne
    @JoinColumn(name = "creado_por")
    private Usuario creadoPor;
}