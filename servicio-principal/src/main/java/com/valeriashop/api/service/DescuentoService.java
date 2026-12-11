package com.valeriashop.api.service;

import com.valeriashop.api.dto.DescuentoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

import java.math.BigDecimal;

@Service
public class DescuentoService {

    @Value("${descuentos.url}")
    private String descuentosUrl;

    private final RestTemplate restTemplate;

    public DescuentoService() {
        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(2000);
        factory.setReadTimeout(2000);

        restTemplate = new RestTemplate(factory);
    }

    public DescuentoResponse calcular(
            BigDecimal precio, String categoria) {

        try {
            return restTemplate.getForObject(
                    descuentosUrl +
                            "/api/descuento?precio={precio}&categoria={categoria}",
                    DescuentoResponse.class,
                    precio,
                    categoria
            );

        } catch (Exception e) {
            return null;
        }
    }
}