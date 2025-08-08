package com.api.interview.BankApi.Repo;

import com.api.interview.BankApi.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRepo extends JpaRepository<Account,Long> {
}
