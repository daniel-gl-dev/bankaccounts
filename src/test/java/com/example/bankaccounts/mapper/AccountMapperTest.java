package com.example.bankaccounts.mapper;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.entity.Account;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountMapperTest {

	private final AccountMapper mapper = new AccountMapper();

	@Test
	@DisplayName("toResponse mapeia Account para AccountResponse")
	void toResponse() {
		Account account = new Account("Maria Silva", "12345678901");
		account.setId(1L);

		AccountResponse response = mapper.toResponse(account);

		assertNotNull(response);
		assertEquals(1L, response.getId());
		assertEquals("Maria Silva", response.getName());
		assertEquals("12345678901", response.getCpf());
	}
}
