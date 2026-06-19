package com.biblioteca.bibilioteca.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** Representa un usuario del sistema (lector o administrador). */
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "Email inválido")
    @NotBlank(message = "El correo es obligatorio")
    @Column(unique = true) // no se permiten correos duplicados
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    private String contrasena; // se almacena encriptada con BCrypt

    private String rol = "USER"; // valores posibles: USER, ADMIN

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();
}
