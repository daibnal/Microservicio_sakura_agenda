package com.sakura.agenda.service;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Map;

public final class Especialidades {

	private static final Map<String, String> ALIAS = Map.ofEntries(
			Map.entry("peluqueria", "cabello"),
			Map.entry("pelo", "cabello"),
			Map.entry("hair", "cabello"),
			Map.entry("manicure", "unas"),
			Map.entry("manicura", "unas"),
			Map.entry("nails", "unas"),
			Map.entry("cejas", "ojos"),
			Map.entry("pestanas", "ojos"),
			Map.entry("lifting", "ojos"),
			Map.entry("eyes", "ojos"));

	private Especialidades() {
	}

	public static boolean coincide(String especialidad, String categoria) {
		String esp = canon(especialidad);
		String cat = canon(categoria);
		return !esp.isEmpty() && esp.equals(cat);
	}

	private static String canon(String valor) {
		String normal = normalizar(valor);
		return ALIAS.getOrDefault(normal, normal);
	}

	private static String normalizar(String valor) {
		if (valor == null) {
			return "";
		}
		String base = Normalizer.normalize(valor.trim().toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
		return base.replaceAll("\\p{M}+", "");
	}

}
