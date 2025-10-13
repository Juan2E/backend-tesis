package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Usuario usuario) {
        var result = new HashMap<String, Object>();
            usuarioService.login(usuario.getUsuario(), usuario.getPassword())
                .ifPresentOrElse(
                        u -> {
                            result.put("status", "ok");
                            result.put("message", "Login exitoso");
                            result.put("rol", u.getRol());
                            // --- ¡CAMBIO CLAVE! AÑADIR EL ID DEL USUARIO ---
                            result.put("id", u.getId()); 
                        },
                        () -> {
                            result.put("status", "error");
                            result.put("message", "Credenciales incorrectas");
                        }
                );
        return result;
    }
}