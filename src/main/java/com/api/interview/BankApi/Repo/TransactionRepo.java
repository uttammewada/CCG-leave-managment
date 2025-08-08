package com.api.interview.BankApi.Repo;

import com.api.interview.BankApi.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepo extends JpaRepository<Transaction,Long> {
}
