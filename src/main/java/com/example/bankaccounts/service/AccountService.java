package com.example.bankaccounts.service;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.dto.CreateAccountRequest;
import com.example.bankaccounts.entity.Account;
import com.example.bankaccounts.exception.DuplicateCpfException;
import com.example.bankaccounts.exception.InvalidCpfException;
import com.example.bankaccounts.mapper.AccountMapper;
import com.example.bankaccounts.repository.AccountRepository;
import com.example.bankaccounts.util.CpfUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

	private static final Logger log = LoggerFactory.getLogger(AccountService.class);

	private final AccountRepository accountRepository;
	private final AccountMapper accountMapper;

	public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
		this.accountRepository = accountRepository;
		this.accountMapper = accountMapper;
	}

	@Transactional
	public AccountResponse create(CreateAccountRequest request) {
		log.info("Criando conta para nome='{}', cpf presente", request.getName());

		String cpf = request.getCpf() != null ? request.getCpf().trim() : "";
		if (!CpfUtils.isValid(cpf)) {
			log.warn("CPF inválido (deve ter 11 dígitos numéricos): valor recebido='{}'", request.getCpf());
			throw new InvalidCpfException("CPF deve conter exatamente 11 dígitos numéricos.");
		}

		if (accountRepository.existsByCpf(cpf)) {
			log.warn("Tentativa de cadastro com CPF já existente");
			throw new DuplicateCpfException("Já existe uma conta cadastrada com este CPF.");
		}

		Account account = new Account(request.getName(), cpf);
		account = accountRepository.save(account);
		log.info("Conta criada com sucesso: id={}", account.getId());

		return accountMapper.toResponse(account);
	}

	public List<AccountResponse> listAll() {
		log.debug("Listando todas as contas");
		List<AccountResponse> list = accountRepository.findAll().stream()
				.map(accountMapper::toResponse)
				.collect(Collectors.toList());
		log.debug("Contas listadas: {} conta(s) -> {}", list.size(), list);
		return list;
	}
}
