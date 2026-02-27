package com.example.bankaccounts.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CpfUtilsTest {

	@Nested
	@DisplayName("isValid retorna true para CPF válido (11 dígitos)")
	class ValidCpf {
		@ParameterizedTest
		@ValueSource(strings = { "12345678901", "00000000000", "11111111111", "98765432100" })
		void aceita11DigitosNumericos(String cpf) {
			assertTrue(CpfUtils.isValid(cpf));
		}
	}

	@Nested
	@DisplayName("isValid retorna false para entrada inválida")
	class InvalidCpf {
		@ParameterizedTest
		@NullAndEmptySource
		void rejeitaNullOuVazio(String cpf) {
			assertFalse(CpfUtils.isValid(cpf));
		}

		@ParameterizedTest
		@ValueSource(strings = { "1", "1234567890", "123456789012" })
		void rejeitaQuantidadeDiferenteDe11(String cpf) {
			assertFalse(CpfUtils.isValid(cpf));
		}

		@ParameterizedTest
		@ValueSource(strings = { "1234567890a", "12345678901 ", " 12345678901", "123.456.789-01", "123456789-01" })
		void rejeitaQuandoContemNaoDigito(String cpf) {
			assertFalse(CpfUtils.isValid(cpf));
		}
	}
}
