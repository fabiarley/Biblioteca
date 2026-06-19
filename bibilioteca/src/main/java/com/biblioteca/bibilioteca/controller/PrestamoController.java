package com.biblioteca.bibilioteca.controller;

import com.biblioteca.bibilioteca.dto.PrestamoRequest;
import com.biblioteca.bibilioteca.model.Prestamo;
import com.biblioteca.bibilioteca.service.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Gestión de préstamos y devoluciones. Base: /api/prestamos */
@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PrestamoController {

    private final PrestamoService prestamoService;

    // GET /api/prestamos
    @GetMapping
    public ResponseEntity<List<Prestamo>> listarTodos() {
        return ResponseEntity.ok(prestamoService.listarTodos());
    }

    // GET /api/prestamos/activos
    @GetMapping("/activos")
    public ResponseEntity<List<Prestamo>> listarActivos() {
        return ResponseEntity.ok(prestamoService.listarActivos());
    }

    // POST /api/prestamos  — body: { idUsuario, idLibro }
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody PrestamoRequest request) {
        try {
            Prestamo prestamo = prestamoService.crearPrestamo(
                request.getIdUsuario(),
                request.getIdLibro()
            );
            return ResponseEntity.ok(prestamo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/prestamos/{id}/devolver
    @PutMapping("/{id}/devolver")
    public ResponseEntity<?> devolver(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(prestamoService.devolverLibro(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
