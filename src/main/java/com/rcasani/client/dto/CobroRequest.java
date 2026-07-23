package com.rcasani.client.dto;

import java.math.BigDecimal;

public record CobroRequest(String cuentaId, BigDecimal cantidad) {
}
