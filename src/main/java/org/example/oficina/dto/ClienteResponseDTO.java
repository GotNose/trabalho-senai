package org.example.oficina.dto;

public record ClienteResponseDTO(
        Integer idCliente,
        String nome,
        String telefone,
        String email
) {
}