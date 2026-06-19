package com.biblioteca.bibilioteca.repository;

import com.biblioteca.bibilioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByDisponibleTrue();
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
}
