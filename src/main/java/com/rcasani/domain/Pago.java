package com.rcasani.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class Pago {
    private final Long clienteId;
    private final Long tarjetaId;
    private final BigDecimal cantidad;
}
