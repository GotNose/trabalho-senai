package org.example.oficina.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record VeiculoRequestDTO(
        @Size(min = 7, max = 7, message = "A placa deve possuir exatamente 7 caracteres")
        String placa,

        String modelo,

        @NotNull(message = "O ano é obrigatório")
        @Positive(message = "O ano deve ser um valor positivo")
        Integer ano,

        @NotNull(message = "A id do cliente e obrigatória")
        Long clienteId
) {
}