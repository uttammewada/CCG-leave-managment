package com.api.interview.BankApi.Dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateAccountRequestDTO {

    @NotBlank(message = "name should not be blank")
    private String ownerName;
}
