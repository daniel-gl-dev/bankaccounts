package com.example.bankaccounts.util;

import java.util.regex.Pattern;

public final class CpfUtils {

	private static final Pattern CPF_PATTERN = Pattern.compile("^\\d{11}$");

	private CpfUtils() {
	}

	/**
	 * Verifica se o CPF é válido: exatamente 11 caracteres, todos numéricos.
	 */
	public static boolean isValid(String cpf) {
		return cpf != null && CPF_PATTERN.matcher(cpf).matches();
	}
}
