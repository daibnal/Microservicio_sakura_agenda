package com.sakura.agenda.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TurnosDia {

	private Long profesionalId;

	private String nombre;

	private List<Reserva> reservas;

}
