package com.example.bankaccounts.exception;

/**
 * Classe base para todas as exceções de negócio, com status HTTP associado.
 */
public abstract class BusinessException extends RuntimeException {

	private final int statusCode;

	protected BusinessException(String message, int statusCode) {
		super(message);
		this.statusCode = statusCode;
	}

	protected BusinessException(String message, int statusCode, Throwable cause) {
		super(message, cause);
		this.statusCode = statusCode;
	}

	public int getStatusCode() {
		return statusCode;
	}
}
