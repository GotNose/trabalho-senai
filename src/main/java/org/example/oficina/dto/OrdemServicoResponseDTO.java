package org.example.oficina.dto;

import java.math.BigDecimal;

public record OrdemServicoResponseDTO(
        Long idOrdemServico,
        String descricaoProblema,
        String status,
        BigDecimal valorServico

) {
}