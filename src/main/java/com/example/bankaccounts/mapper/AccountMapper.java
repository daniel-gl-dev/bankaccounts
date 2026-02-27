package com.example.bankaccounts.mapper;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

	public AccountResponse toResponse(Account account) {
		return new AccountResponse(
				account.getId(),
				account.getName(),
				account.getCpf()
		);
	}
}
