package com.rcasani.repository;

import com.rcasani.domain.Pago;
import com.rcasani.infraestructure.entity.CobroEntity;
import com.rcasani.infraestructure.repository.PagoRepositoryJPA;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class PagoRepository {

    private final PagoRepositoryJPA repository;

    public void guardar(Pago pago) {
        CobroEntity entity = new CobroEntity();
        entity.setClienteId(pago.getClienteId());
        entity.setTarjetaId(pago.getTarjetaId());
        entity.setCantidad(pago.getCantidad());

        repository.save(entity);
    }
}
