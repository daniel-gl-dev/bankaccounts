package com.example.bankaccounts.controller;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@MockBean
	private AccountService accountService;

	@Test
	@DisplayName("POST /accounts com dados válidos retorna 201 e body com conta")
	void create_comDadosValidos_retorna201() throws Exception {
		String body = "{\"name\":\"Maria Silva\",\"cpf\":\"12345678901\"}";
		AccountResponse response = new AccountResponse(1L, "Maria Silva", "12345678901");
		when(accountService.create(any())).thenReturn(response);

		mockMvc.perform(post("/accounts")
						.contentType(MediaType.APPLICATION_JSON)
						.content(body))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.name").value("Maria Silva"))
				.andExpect(jsonPath("$.cpf").value("12345678901"));
	}

	@Test
	@DisplayName("GET /accounts retorna 200 e lista de contas")
	void list_retorna200() throws Exception {
		AccountResponse account = new AccountResponse(1L, "Maria", "12345678901");
		when(accountService.listAll()).thenReturn(List.of(account));

		mockMvc.perform(get("/accounts"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1))
				.andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[0].name").value("Maria"))
				.andExpect(jsonPath("$[0].cpf").value("12345678901"));
	}

	@Test
	@DisplayName("GET /accounts sem contas retorna 200 e array vazio")
	void list_semContas_retornaArrayVazio() throws Exception {
		when(accountService.listAll()).thenReturn(List.of());

		mockMvc.perform(get("/accounts"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(0));
	}
}
