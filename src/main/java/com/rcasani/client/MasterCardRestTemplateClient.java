package com.rcasani.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rcasani.client.dto.CobroRequest;
import com.rcasani.client.dto.CobroResponse;
import com.rcasani.client.dto.ConsultarSaldoRequest;
import com.rcasani.client.dto.ConsultarSaldoResponse;
import com.rcasani.error.CobroErrorException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Slf4j
@Component
public class MasterCardRestTemplateClient {

    private final String baseUrl;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public MasterCardRestTemplateClient(
            @Value("${http-clients.external.api-mastercad-service-v1.base-url}")
            String baseUrl,
            RestTemplate restTemplate,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public ConsultarSaldoResponse consultarSaldo(Long tarjetaId, BigDecimal cantidadRequerida) {
        ConsultarSaldoRequest request = new ConsultarSaldoRequest(tarjetaId.toString(), cantidadRequerida);

        return restTemplate.postForObject(baseUrl + "/cuenta/consultar-saldo", request, ConsultarSaldoResponse.class);
    }

    public CobroResponse cobro(Long tarjetaId, BigDecimal cantidad) {
        CobroRequest request = new CobroRequest(tarjetaId.toString(), cantidad);

        try {
            ResponseEntity<CobroResponse> response = restTemplate.exchange(baseUrl + "/cuenta/cobro",
                    HttpMethod.POST,
                    new HttpEntity<>(request),
                    CobroResponse.class);

            return response.getBody();

        } catch (HttpClientErrorException | HttpServerErrorException ex) {

            HttpStatusCode estado = ex.getStatusCode();
            String body = ex.getResponseBodyAsString();

            CobroResponse cobroResponse;

            try {
                cobroResponse = objectMapper.readValue(body, CobroResponse.class);
            } catch (Exception mapperException) {
                throw new RuntimeException(mapperException.getMessage(), mapperException.getCause());
            }

            log.error("Error estado: {}, body: {}", estado, body);

            throw new CobroErrorException("Error from VISA API: [status = " + estado + "]", cobroResponse.estado(), estado.value());
        }
    }
}
