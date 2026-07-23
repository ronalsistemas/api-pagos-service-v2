package com.rcasani.controller;

import com.rcasani.domain.ConsultarSaldo;
import com.rcasani.dto.ConsultarSaldoRequest;
import com.rcasani.service.ConsultarSaldoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/pagos")
public class ConsultarSaldoController {

    private final ConsultarSaldoService service;

    public ConsultarSaldoController(ConsultarSaldoService service) {
        this.service = service;
    }

    @PostMapping("/consultar-saldo")
    public ResponseEntity<Void> consultarSaldo(@RequestBody ConsultarSaldoRequest request) {
        log.info("Consultar saldo");
        ConsultarSaldo consultarSaldo = ConsultarSaldo.crearNuevo(request.clienteId(), request.tarjetaId(), request.cantidadRequerida());
        if (service.verificarFondos(consultarSaldo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
