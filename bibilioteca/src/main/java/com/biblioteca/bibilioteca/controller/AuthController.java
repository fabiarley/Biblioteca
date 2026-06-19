package com.biblioteca.bibilioteca.controller;

import com.biblioteca.bibilioteca.dto.AuthResponse;
import com.biblioteca.bibilioteca.dto.LoginRequest;
import com.biblioteca.bibilioteca.dto.RegisterRequest;
import com.biblioteca.bibilioteca.model.Usuario;
import com.biblioteca.bibilioteca.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/** Endpoints de autenticación: registro e inicio de sesión. */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

    // POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody RegisterRequest request) {
        try {
            Usuario usuario = new Usuario();
            usuario.setNombre(request.getNombre());
            usuario.setCorreo(request.getCorreo());
            usuario.setContrasena(request.getContrasena());

            Usuario nuevoUsuario = usuarioService.registrarUsuario(usuario);

            return ResponseEntity.ok(new AuthResponse(
                "token-temporal",
                "Bearer",
                nuevoUsuario.getIdUsuario(),
                nuevoUsuario.getNombre(),
                nuevoUsuario.getCorreo(),
                nuevoUsuario.getRol()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Usuario usuario = usuarioService.buscarPorCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

            // Verificar contraseña contra el hash almacenado
            if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
                throw new RuntimeException("Credenciales inválidas");
            }

            return ResponseEntity.ok(new AuthResponse(
                "token-temporal",
                "Bearer",
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
