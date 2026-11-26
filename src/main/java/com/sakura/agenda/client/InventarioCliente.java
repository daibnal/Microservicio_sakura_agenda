package com.sakura.agenda.client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sakura.agenda.exception.ReglaNegocioException;
import com.sakura.agenda.model.LineaConsumo;

@Component
public class InventarioCliente {

	@Autowired
	private RestTemplate restTemplate;

	@Value("${sakura.inventario.url}")
	private String baseUrl;

	public void consumir(Long reservaId, Long prestacionId, List<LineaConsumo> lineas, String categoria,
			String authorization) {
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			if (authorization != null) {
				headers.set(HttpHeaders.AUTHORIZATION, authorization);
			}
			Map<String, Object> cuerpo = new HashMap<>();
			cuerpo.put("reservaId", reservaId);
			cuerpo.put("prestacionId", prestacionId);
			cuerpo.put("categoria", categoria);
			cuerpo.put("lineas", lineas == null ? List.of() : lineas);
			restTemplate.exchange(baseUrl + "/api/v1/insumos/consumos", HttpMethod.POST,
					new HttpEntity<>(cuerpo, headers), String.class);
		} catch (HttpClientErrorException ex) {
			throw new ReglaNegocioException(mensaje(ex));
		} catch (RestClientException ex) {
			throw new ReglaNegocioException("No se pudieron descontar los insumos");
		}
	}

	private String mensaje(HttpClientErrorException ex) {
		try {
			JsonNode nodo = new ObjectMapper().readTree(ex.getResponseBodyAsString());
			if (nodo.hasNonNull("mensaje")) {
				return nodo.get("mensaje").asText();
			}
		} catch (Exception ignored) {
			return "No se pudieron descontar los insumos";
		}
		return "No se pudieron descontar los insumos";
	}

}
