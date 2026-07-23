package com.rcasani.repository;

import com.rcasani.domain.ConsultarSaldo;
import com.rcasani.infraestructure.entity.ConsultarSaldoEntity;
import com.rcasani.infraestructure.repository.ConsultarSaldoRepositoryJPA;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class ConsultarSaldoRepository {

    private final ConsultarSaldoRepositoryJPA repository;

    public boolean guardarResultado(ConsultarSaldo consultarSaldo, boolean tieneFondos) {
        ConsultarSaldoEntity entity = new ConsultarSaldoEntity(
                consultarSaldo.getId(),
                consultarSaldo.getClienteId(),
                consultarSaldo.getTarjetaId(),
                consultarSaldo.getCantidadRequerida(),
                tieneFondos
        );
        repository.save(entity);
        return tieneFondos;
    }
}
