package com.sakura.agenda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sakura.agenda.client.SesionGuard;
import com.sakura.agenda.model.Notificacion;
import com.sakura.agenda.repository.NotificacionRepository;

@RestController
@RequestMapping("/api/v1/notificaciones")
public class NotificacionController {

	@Autowired
	private NotificacionRepository notificacionRepository;

	@Autowired
	private SesionGuard sesionGuard;

	@GetMapping
	public List<Notificacion> recientes(
			@RequestHeader(value = "Authorization", required = false) String authorization) {
		sesionGuard.exigirAdmin(authorization);
		return notificacionRepository.findTop30ByOrderByCreadaEnDesc();
	}

}
