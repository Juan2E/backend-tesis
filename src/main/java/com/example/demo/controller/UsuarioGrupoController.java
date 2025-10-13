package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.Grupo;
import com.example.demo.model.Usuario;
import com.example.demo.model.UsuarioGrupo;
import com.example.demo.repository.GrupoRepository;
import com.example.demo.repository.UsuarioGrupoRepository;
import com.example.demo.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuario-grupo")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") 
public class UsuarioGrupoController {

    private final UsuarioGrupoRepository usuarioGrupoRepo;
    private final UsuarioRepository usuarioRepo;
    private final GrupoRepository grupoRepo;

    // Un empleado se une a un grupo (solo una vez)
    @PostMapping("/unir")
    public ResponseEntity<?> unirEmpleadoAGrupo(@RequestParam Long idEmpleado, @RequestParam Long idGrupo) {
        
        // 1. Validar Empleado
        Usuario empleado = usuarioRepo.findById(idEmpleado)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado"));
        
        // VALIDACIÓN: Comprueba el rol como String, sin importar mayúsculas/minúsculas
        if (!"EMPLEADO".equalsIgnoreCase(empleado.getRol())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Solo los EMPLEADOS pueden unirse a grupos");
        }
        
        // 2. Verificar si ya pertenece a un grupo
        if (usuarioGrupoRepo.findByUsuario(empleado).isPresent()) {
            return ResponseEntity.badRequest().body("El empleado ya pertenece a un grupo");
        }

        // 3. Obtener Grupo
        Grupo grupo = grupoRepo.findById(idGrupo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Grupo no encontrado"));
        
        // 4. Crear y guardar la relación
        UsuarioGrupo ug = new UsuarioGrupo();
        ug.setUsuario(empleado);
        ug.setGrupo(grupo);
        usuarioGrupoRepo.save(ug);

        return ResponseEntity.ok("Empleado unido al grupo correctamente");
    }
}