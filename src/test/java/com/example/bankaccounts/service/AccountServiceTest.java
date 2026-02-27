package com.example.bankaccounts.service;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.dto.CreateAccountRequest;
import com.example.bankaccounts.entity.Account;
import com.example.bankaccounts.exception.DuplicateCpfException;
import com.example.bankaccounts.exception.InvalidCpfException;
import com.example.bankaccounts.mapper.AccountMapper;
import com.example.bankaccounts.repository.AccountRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

	@Mock
	private AccountRepository accountRepository;

	@Mock
	private AccountMapper accountMapper;

	@InjectMocks
	private AccountService accountService;

	private static final String CPF_VALIDO = "12345678901";
	private static final String NOME = "Maria Silva";

	@Nested
	@DisplayName("create")
	class Create {

		@Test
		@DisplayName("cria conta com sucesso e retorna response")
		void sucesso() {
			CreateAccountRequest request = new CreateAccountRequest(NOME, CPF_VALIDO);
			Account accountSalvo = new Account(NOME, CPF_VALIDO);
			accountSalvo.setId(1L);
			AccountResponse response = new AccountResponse(1L, NOME, CPF_VALIDO);

			when(accountRepository.existsByCpf(CPF_VALIDO)).thenReturn(false);
			when(accountRepository.save(any(Account.class))).thenReturn(accountSalvo);
			when(accountMapper.toResponse(accountSalvo)).thenReturn(response);

			AccountResponse result = accountService.create(request);

			assertNotNull(result);
			assertEquals(1L, result.getId());
			assertEquals(NOME, result.getName());
			assertEquals(CPF_VALIDO, result.getCpf());
			verify(accountRepository).existsByCpf(CPF_VALIDO);
			verify(accountRepository).save(any(Account.class));
		}

		@Test
		@DisplayName("lança InvalidCpfException quando CPF tem menos de 11 dígitos")
		void cpfInvalidoMenosDe11Digitos() {
			CreateAccountRequest request = new CreateAccountRequest(NOME, "1234567890");

			assertThrows(InvalidCpfException.class, () -> accountService.create(request));
			verify(accountRepository, never()).save(any());
		}

		@Test
		@DisplayName("lança InvalidCpfException quando CPF contém letra")
		void cpfInvalidoComLetra() {
			CreateAccountRequest request = new CreateAccountRequest(NOME, "1234567890a");

			assertThrows(InvalidCpfException.class, () -> accountService.create(request));
			verify(accountRepository, never()).save(any());
		}

		@Test
		@DisplayName("lança InvalidCpfException quando CPF é null")
		void cpfNull() {
			CreateAccountRequest request = new CreateAccountRequest(NOME, null);

			assertThrows(InvalidCpfException.class, () -> accountService.create(request));
			verify(accountRepository, never()).save(any());
		}

		@Test
		@DisplayName("lança DuplicateCpfException quando CPF já existe")
		void cpfDuplicado() {
			CreateAccountRequest request = new CreateAccountRequest(NOME, CPF_VALIDO);
			when(accountRepository.existsByCpf(CPF_VALIDO)).thenReturn(true);

			assertThrows(DuplicateCpfException.class, () -> accountService.create(request));
			verify(accountRepository, never()).save(any());
		}
	}

	@Nested
	@DisplayName("listAll")
	class ListAll {

		@Test
		@DisplayName("retorna lista vazia quando não há contas")
		void listaVazia() {
			when(accountRepository.findAll()).thenReturn(List.of());

			List<AccountResponse> result = accountService.listAll();

			assertNotNull(result);
			assertTrue(result.isEmpty());
			verify(accountRepository).findAll();
		}

		@Test
		@DisplayName("retorna lista de contas mapeadas")
		void listaComContas() {
			Account account = new Account(NOME, CPF_VALIDO);
			account.setId(1L);
			AccountResponse response = new AccountResponse(1L, NOME, CPF_VALIDO);
			when(accountRepository.findAll()).thenReturn(List.of(account));
			when(accountMapper.toResponse(account)).thenReturn(response);

			List<AccountResponse> result = accountService.listAll();

			assertNotNull(result);
			assertEquals(1, result.size());
			assertEquals(1L, result.get(0).getId());
			assertEquals(NOME, result.get(0).getName());
			assertEquals(CPF_VALIDO, result.get(0).getCpf());
			verify(accountRepository).findAll();
		}
	}
}
