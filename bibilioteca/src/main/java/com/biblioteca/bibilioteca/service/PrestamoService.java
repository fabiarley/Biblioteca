package com.biblioteca.bibilioteca.service;

import com.biblioteca.bibilioteca.model.Libro;
import com.biblioteca.bibilioteca.model.Prestamo;
import com.biblioteca.bibilioteca.model.Usuario;
import com.biblioteca.bibilioteca.repository.PrestamoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/** Lógica de negocio para préstamos y devoluciones de libros. */
@Service
@RequiredArgsConstructor
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final LibroService libroService;
    private final UsuarioService usuarioService;

    /**
     * Crea un préstamo activo y marca el libro como no disponible.
     * La devolución esperada se calcula a 15 días desde hoy.
     */
    @Transactional
    public Prestamo crearPrestamo(Long idUsuario, Long idLibro) {
        Usuario usuario = usuarioService.buscarPorId(idUsuario)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Libro libro = libroService.buscarPorId(idLibro)
            .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        if (!libro.getDisponible()) {
            throw new RuntimeException("El libro no está disponible");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucionEsperada(LocalDate.now().plusDays(15));
        prestamo.setEstado("ACTIVO");

        // Marcar libro como no disponible
        libro.setDisponible(false);
        libroService.actualizarLibro(idLibro, libro);

        return prestamoRepository.save(prestamo);
    }

    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }

    public List<Prestamo> listarActivos() {
        return prestamoRepository.findByEstado("ACTIVO");
    }

    /** Registra la devolución de un libro y lo vuelve a marcar como disponible. */
    @Transactional
    public Prestamo devolverLibro(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
            .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.setFechaDevolucionReal(LocalDate.now());
        prestamo.setEstado("DEVUELTO");

        // Marcar libro como disponible nuevamente
        Libro libro = prestamo.getLibro();
        libro.setDisponible(true);
        libroService.actualizarLibro(libro.getIdLibro(), libro);

        return prestamoRepository.save(prestamo);
    }
}
