package com.api.interview.BankApi.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountResponseDTO {
    private long id;
    private double balance;
}
