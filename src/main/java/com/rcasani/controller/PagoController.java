package com.rcasani.controller;

import com.rcasani.domain.Pago;
import com.rcasani.dto.CobroRequest;
import com.rcasani.service.PagoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService service;

    public PagoController(PagoService service) {
        this.service = service;
    }

    @PostMapping("/cobro")
    public void cobro(@RequestBody CobroRequest cobroRequest) {
        log.info("Importe cobrado");

        Pago pago = new Pago(cobroRequest.clienteId(), cobroRequest.tarjetaId(), cobroRequest.cantidad());
        service.Pago(pago);
    }
}
