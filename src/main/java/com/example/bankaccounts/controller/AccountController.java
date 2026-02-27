package com.example.bankaccounts.controller;

import com.example.bankaccounts.dto.AccountResponse;
import com.example.bankaccounts.dto.CreateAccountRequest;
import com.example.bankaccounts.service.AccountService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AccountController {

	private static final Logger log = LoggerFactory.getLogger(AccountController.class);

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@PostMapping
	public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
		log.info("POST /accounts - criando nova conta");
		AccountResponse response = accountService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<AccountResponse>> list() {
		log.info("GET /accounts - listando contas");
		List<AccountResponse> accounts = accountService.listAll();
		return ResponseEntity.ok(accounts);
	}
}
