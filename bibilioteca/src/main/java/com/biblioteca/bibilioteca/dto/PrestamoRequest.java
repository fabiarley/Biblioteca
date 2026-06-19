package com.biblioteca.bibilioteca.dto;

import lombok.Data;

@Data
public class PrestamoRequest {
    private Long idUsuario;
    private Long idLibro;
}
