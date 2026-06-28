package com.biblioteca.bibilioteca.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/** Registra el préstamo de un libro a un usuario. */
@Entity
@Table(name = "prestamos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPrestamo;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro libro;

    @Column(name = "fecha_prestamo")
    private LocalDate fechaPrestamo;

    @Column(name = "fecha_devolucion_esperada")
    private LocalDate fechaDevolucionEsperada; // 15 días desde el préstamo

    @Column(name = "fecha_devolucion_real")
    private LocalDate fechaDevolucionReal; // null si aún no se devolvió

    private String estado = "ACTIVO"; // ACTIVO o DEVUELTO
}
