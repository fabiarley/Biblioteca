package com.biblioteca.bibilioteca.service;

import com.biblioteca.bibilioteca.model.Libro;
import com.biblioteca.bibilioteca.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/** Lógica de negocio para la gestión del catálogo de libros. */
@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository libroRepository;

    public Libro crearLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    /** Retorna solo los libros que no están prestados actualmente. */
    public List<Libro> listarDisponibles() {
        return libroRepository.findByDisponibleTrue();
    }

    public Optional<Libro> buscarPorId(Long id) {
        return libroRepository.findById(id);
    }

    /** Actualiza los datos de un libro existente. Lanza excepción si no se encuentra. */
    public Libro actualizarLibro(Long id, Libro libroActualizado) {
        return libroRepository.findById(id)
            .map(libro -> {
                libro.setTitulo(libroActualizado.getTitulo());
                libro.setAutor(libroActualizado.getAutor());
                libro.setAño(libroActualizado.getAño());
                libro.setIsbn(libroActualizado.getIsbn());
                libro.setDisponible(libroActualizado.getDisponible());
                return libroRepository.save(libro);
            })
            .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }
}
