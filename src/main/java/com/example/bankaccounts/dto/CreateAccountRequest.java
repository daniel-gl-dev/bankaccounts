package com.example.bankaccounts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateAccountRequest {

	@NotBlank(message = "Nome é obrigatório")
	@Size(min = 1, max = 255)
	private String name;

	@NotBlank(message = "CPF é obrigatório")
	private String cpf;

	public CreateAccountRequest() {
	}

	public CreateAccountRequest(String name, String cpf) {
		this.name = name;
		this.cpf = cpf;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
}
