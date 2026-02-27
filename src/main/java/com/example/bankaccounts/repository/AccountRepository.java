package com.example.bankaccounts.repository;

import com.example.bankaccounts.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

	boolean existsByCpf(String cpf);

	Optional<Account> findByCpf(String cpf);
}
