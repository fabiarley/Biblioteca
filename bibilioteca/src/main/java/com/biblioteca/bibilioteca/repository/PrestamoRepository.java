package com.biblioteca.bibilioteca.repository;

import com.biblioteca.bibilioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByEstado(String estado);
    List<Prestamo> findByUsuarioIdUsuario(Long idUsuario);
}
