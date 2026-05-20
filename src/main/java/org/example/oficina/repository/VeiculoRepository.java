package org.example.oficina.repository;

import org.example.oficina.entity.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByPlacaContainingIgnoreCase(String placa);

    List<Veiculo> findByCliente_IdCliente(Long idCliente);
}