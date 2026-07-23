package com.rcasani.infraestructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Entity
@Table(name = "consultar_saldo")
@NoArgsConstructor
@AllArgsConstructor
public class ConsultarSaldoEntity {

    @Id
    private UUID id;
    private Long clienteId;
    private Long tarjetaId;
    private BigDecimal cantidadRequerida;
    private boolean tieneFondos;
}
