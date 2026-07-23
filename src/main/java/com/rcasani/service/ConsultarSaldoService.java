package com.rcasani.service;

import com.rcasani.client.MasterCardRestTemplateClient;
import com.rcasani.client.dto.ConsultarSaldoResponse;
import com.rcasani.domain.ConsultarSaldo;
import com.rcasani.repository.ConsultarSaldoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class ConsultarSaldoService {

    private final ConsultarSaldoRepository repository;
    private final MasterCardRestTemplateClient visaClient;

    public boolean verificarFondos(ConsultarSaldo consultarSaldo) {

        ConsultarSaldoResponse response = visaClient.consultarSaldo(consultarSaldo.getTarjetaId(), consultarSaldo.getCantidadRequerida());

        consultarSaldo.setId(UUID.randomUUID());

        return repository.guardarResultado(consultarSaldo, response.suficiente());
    }
}
