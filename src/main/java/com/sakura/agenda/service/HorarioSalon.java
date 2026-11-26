package com.sakura.agenda.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.sakura.agenda.exception.ReglaNegocioException;

public final class HorarioSalon {

	public static final LocalTime APERTURA_SEMANA = LocalTime.of(9, 0);
	public static final LocalTime APERTURA_SABADO = LocalTime.of(10, 0);
	public static final LocalTime CIERRE = LocalTime.of(19, 0);

	private HorarioSalon() {
	}

	public static void validar(LocalDate fecha, LocalTime inicio, int duracionMinutos) {
		if (fecha == null || inicio == null) {
			throw new ReglaNegocioException("El horario está fuera del horario de atención del salón");
		}
		if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
			throw new ReglaNegocioException("El domingo el salón está cerrado");
		}
		LocalTime apertura = fecha.getDayOfWeek() == DayOfWeek.SATURDAY ? APERTURA_SABADO : APERTURA_SEMANA;
		if (inicio.isBefore(apertura)) {
			throw new ReglaNegocioException("El horario es anterior a la apertura del salón");
		}
		LocalDateTime fin = LocalDateTime.of(fecha, inicio).plusMinutes(Math.max(duracionMinutos, 0));
		if (!fin.toLocalDate().equals(fecha) || !fin.toLocalTime().isAfter(inicio) || fin.toLocalTime().isAfter(CIERRE)) {
			throw new ReglaNegocioException("El servicio terminaría después del cierre (19:00)");
		}
	}

	public static boolean acepta(LocalDate fecha, LocalTime inicio, int duracionMinutos) {
		try {
			validar(fecha, inicio, duracionMinutos);
			return true;
		} catch (ReglaNegocioException ex) {
			return false;
		}
	}

}
