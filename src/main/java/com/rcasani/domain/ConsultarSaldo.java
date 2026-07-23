package com.rcasani.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ConsultarSaldo {

    private UUID id;
    private Long clienteId;
    private Long tarjetaId;
    private BigDecimal cantidadRequerida;

    public static ConsultarSaldo crearNuevo(Long clienteId, Long tarjetaId, BigDecimal cantidadRequerida) {
        return new ConsultarSaldo(null, clienteId, tarjetaId, cantidadRequerida);
    }
}
