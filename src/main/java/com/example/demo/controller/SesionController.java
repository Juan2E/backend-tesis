package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Sesion;
import com.example.demo.service.SesionService;

@RestController
@RequestMapping("/api/sesiones")
@CrossOrigin(origins = "*")
public class SesionController {

    private final SesionService sesionService;

    public SesionController(SesionService sesionService) {
        this.sesionService = sesionService;
    }

    @GetMapping
    public List<Sesion> listar() {
        return sesionService.listarSesiones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sesion> obtenerPorId(@PathVariable Integer id) {
        return sesionService.obtenerSesionPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Sesion guardar(@RequestBody Sesion sesion) {
        return sesionService.guardarSesion(sesion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sesion> actualizar(@PathVariable Integer id, @RequestBody Sesion sesion) {
        return sesionService.obtenerSesionPorId(id)
                .map(existing -> {
                    sesion.setSesionID(id);
                    return ResponseEntity.ok(sesionService.guardarSesion(sesion));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (sesionService.obtenerSesionPorId(id).isPresent()) {
            sesionService.eliminarSesion(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}