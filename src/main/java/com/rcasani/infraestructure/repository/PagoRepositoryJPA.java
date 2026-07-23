package com.rcasani.infraestructure.repository;

import com.rcasani.infraestructure.entity.CobroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoRepositoryJPA extends JpaRepository<CobroEntity, Long> {
}
