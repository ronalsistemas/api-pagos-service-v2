package com.rcasani.dto;

import java.math.BigDecimal;

public record CobroRequest(Long clienteId, Long tarjetaId, BigDecimal cantidad) {
}
