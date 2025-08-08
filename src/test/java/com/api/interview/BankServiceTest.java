package com.api.interview;

import com.api.interview.BankApi.Dto.AccountResponseDTO;
import com.api.interview.BankApi.Repo.ServiceRepo;
import com.api.interview.BankApi.model.Account;
import com.api.interview.BankApi.service.BankService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BankServiceTest {

    @InjectMocks
    BankService service;

    @Mock
    ServiceRepo repo;

    @Test
    public void createAccountAndReturnResult(){
        Account account = new Account();
        account.setOwnerName("Uttam");
        account.setBalance(0.0);
        account.setId(1L);

        when(repo.save(any(Account.class))).thenReturn(account);

        AccountResponseDTO expected = service.createAccount(account.getOwnerName());

        Assertions.assertEquals(account.getBalance(),expected.getBalance());
    }


}
