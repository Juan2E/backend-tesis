package com.example.demo.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Sesion;
import com.example.demo.repository.SesionRepository;

@Service
public class SesionService {

    private final SesionRepository sesionRepository;

    public SesionService(SesionRepository sesionRepository) {
        this.sesionRepository = sesionRepository;
    }

    public List<Sesion> listarSesiones() {
        return sesionRepository.findAll();
    }

    public Optional<Sesion> obtenerSesionPorId(Integer id) {
        return sesionRepository.findById(id);
    }

    public Sesion guardarSesion(Sesion sesion) {
        return sesionRepository.save(sesion);
    }

    public void eliminarSesion(Integer id) {
        sesionRepository.deleteById(id);
    }
}
