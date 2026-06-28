package com.biblioteca.bibilioteca.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nombre;
    private String correo;
    private String contrasena;
}
