package com.cursospring.pedidos.infrastructure.adapter.out.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.cursospring.pedidos.application.usecase.out.FacturacionPort;
import com.cursospring.pedidos.infrastructure.adapter.out.rest.dtos.AsientoRequestDto;

@Component
public class FacturacionAdapterRest implements FacturacionPort {
	private static final Logger log = LoggerFactory.getLogger(FacturacionAdapterRest.class);

	private final RestClient restClient;

	public FacturacionAdapterRest(@Value("${facturacion.url}") String urlFacturacion) {
		this.restClient = RestClient.create(urlFacturacion);
	}

	@Override
	public void registrarAsiento(Integer idPedido, String producto, Double total) {
		try {
			restClient.post()
					.uri("/asientos")
					.contentType(MediaType.APPLICATION_JSON)
					.body(new AsientoRequestDto(idPedido, producto, total))
					.retrieve()
					.toBodilessEntity();
		} catch (RestClientException e) {
			log.warn("No se pudo registrar el asiento del pedido {}: {}", idPedido, e.getMessage());
		}
	}

}
