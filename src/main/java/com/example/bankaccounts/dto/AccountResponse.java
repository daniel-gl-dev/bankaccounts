package com.example.bankaccounts.dto;

public class AccountResponse {

	private Long id;
	private String name;
	private String cpf;

	public AccountResponse() {
	}

	public AccountResponse(Long id, String name, String cpf) {
		this.id = id;
		this.name = name;
		this.cpf = cpf;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	@Override
	public String toString() {
		return "AccountResponse{id=" + id + ", name='" + name + "', cpf='" + cpf + "'}";
	}
}
