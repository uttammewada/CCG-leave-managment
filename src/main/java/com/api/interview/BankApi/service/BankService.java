package com.api.interview.BankApi.service;

import com.api.interview.BankApi.Dto.AccountResponseDTO;
import com.api.interview.BankApi.Repo.ServiceRepo;
import com.api.interview.BankApi.Repo.TransactionRepo;
import com.api.interview.BankApi.exceptions.ResourceNotFoundException;
import com.api.interview.BankApi.model.Account;
import com.api.interview.BankApi.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class BankService {

    @Autowired
    ServiceRepo repo;

    @Autowired
    TransactionRepo trRepo;


    public AccountResponseDTO createAccount(String ownerName){
        Account acc = new Account();
        acc.setOwnerName(ownerName);
        acc.setBalance(0.0);
        acc = repo.save(acc);

        return new AccountResponseDTO(acc.getId(),acc.getBalance());

    }

    public Transaction depositeBalance(long id, double balance) {
        Account acc = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account does not exist"));
        if(balance < 0){
            throw new ResourceNotFoundException("balance should be greater then 0 ");
        }
        acc.setBalance(balance + acc.getBalance());
        Transaction tr = new Transaction();
        tr.setAmount(balance);
        tr.setStatus("Successfull");
        tr.setType("Withdraw");
        tr.setSourceId(id);
        tr.setTime(LocalDateTime.now());
        trRepo.save(tr);
        return tr;
    }

    public Transaction withdrawBalance(long id, double balance) {
        Account acc = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account does not exist"));
        if(balance < 0){
            throw new ResourceNotFoundException("balance should be greater then 0 ");
        }
        if(acc.getBalance() < balance){
            throw new ResourceNotFoundException("Insufficient balance");
        }
        acc.setBalance(acc.getBalance() - balance);
        Transaction tr = new Transaction();
        tr.setAmount(balance);
        tr.setStatus("Successfull");
        tr.setType("Withdraw");
        tr.setSourceId(id);
        tr.setTime(LocalDateTime.now());
        trRepo.save(tr);
        return tr;
    }

    public AccountResponseDTO getAccountDetails(long id) {
        Account acc = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account does not exist"));
        return new AccountResponseDTO(acc.getId(), acc.getBalance());
    }
}

