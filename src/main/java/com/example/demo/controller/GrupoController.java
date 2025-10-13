package com.example.demo.controller;

import java.util.List; 

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping; // ⬅️ ¡Añadida la importación!
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; // ⬅️ ¡Añadida la importación!
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.Grupo;
import com.example.demo.model.Usuario;
import com.example.demo.repository.GrupoRepository;
import com.example.demo.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/grupos")
@RequiredArgsConstructor // Asegúrate de que esta anotación esté presente si usas Lombok
@CrossOrigin(origins = "*") // Permite la conexión desde el frontend de React
public class GrupoController {

    private final GrupoRepository grupoRepo;
    private final UsuarioRepository usuarioRepo;

    // ENDPOINT: LISTAR TODOS LOS GRUPOS (GET)
    @GetMapping
    public ResponseEntity<List<Grupo>> listarGrupos() {
        List<Grupo> grupos = grupoRepo.findAll();
        return ResponseEntity.ok(grupos);
    }
    
    // ENDPOINT: CREAR GRUPO (POST)
    @PostMapping("/crear")
    public ResponseEntity<?> crearGrupo(@RequestParam Long idJefe, @RequestBody Grupo nuevoGrupo) {
        
        Usuario jefe = usuarioRepo.findById(idJefe)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Jefe no encontrado"));
        
        // VALIDACIÓN: Comprueba el rol 
        if (!"JEFE".equalsIgnoreCase(jefe.getRol())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Solo un JEFE puede crear grupos");
        }
        
        nuevoGrupo.setCreadoPor(jefe);
        grupoRepo.save(nuevoGrupo);
        return ResponseEntity.ok("Grupo creado correctamente");
    }

    // ENDPOINT: ELIMINAR GRUPO (DELETE)
    @DeleteMapping("/eliminar/{idGrupo}")
    public ResponseEntity<String> eliminarGrupo(@PathVariable Long idGrupo) {
        
        // 1. Verificar si el grupo existe
        if (!grupoRepo.existsById(idGrupo)) {
            // Devuelve 404 si no se encuentra
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grupo con ID " + idGrupo + " no encontrado.");
        }
        
        // 2. Eliminar el grupo
        grupoRepo.deleteById(idGrupo);
        
        // 3. Devolver respuesta 200 OK
        return ResponseEntity.ok("Grupo con ID " + idGrupo + " eliminado correctamente.");
    }
}