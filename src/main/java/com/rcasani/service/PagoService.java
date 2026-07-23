package com.rcasani.service;

import com.rcasani.client.MasterCardRestTemplateClient;
import com.rcasani.domain.Pago;
import com.rcasani.repository.PagoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final MasterCardRestTemplateClient visaClient;

    public void Pago(Pago pago) {

        visaClient.cobro(pago.getTarjetaId(), pago.getCantidad());

        pagoRepository.guardar(pago);
    }
}
