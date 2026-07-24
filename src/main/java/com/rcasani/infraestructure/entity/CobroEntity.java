package com.rcasani.infraestructure.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "cargos_cobro")
public class CobroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tarjetaId;
    private Long clienteId;
    private BigDecimal cantidad;
}
