package com.example.bankaccounts.exception;

import org.springframework.http.HttpStatus;

public class InvalidCpfException extends BusinessException {

	public InvalidCpfException(String message) {
		super(message, HttpStatus.BAD_REQUEST.value());
	}

	public InvalidCpfException(String message, Throwable cause) {
		super(message, HttpStatus.BAD_REQUEST.value(), cause);
	}
}
