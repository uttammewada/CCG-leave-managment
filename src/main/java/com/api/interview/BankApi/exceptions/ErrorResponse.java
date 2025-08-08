package com.api.interview.BankApi.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponse   {
    private String message;
    private LocalDateTime time;
}
