package com.example.bankaccounts.exception;

import org.springframework.http.HttpStatus;

public class DuplicateCpfException extends BusinessException {

	public DuplicateCpfException(String message) {
		super(message, HttpStatus.CONFLICT.value());
	}

	public DuplicateCpfException(String message, Throwable cause) {
		super(message, HttpStatus.CONFLICT.value(), cause);
	}
}
