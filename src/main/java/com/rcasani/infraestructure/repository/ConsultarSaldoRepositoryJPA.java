package com.rcasani.infraestructure.repository;

import com.rcasani.infraestructure.entity.ConsultarSaldoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConsultarSaldoRepositoryJPA extends JpaRepository<ConsultarSaldoEntity, UUID> {
}
