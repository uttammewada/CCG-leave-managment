package com.api.interview.BankApi.Controller;

import com.api.interview.BankApi.Dto.AccountResponseDTO;
import com.api.interview.BankApi.Dto.CreateAccountRequestDTO;
import com.api.interview.BankApi.Dto.TransactionDTO;
import com.api.interview.BankApi.model.Transaction;
import com.api.interview.BankApi.service.BankService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank/account")
public class BankController {

    @Autowired
    BankService service ;

    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@Valid @RequestBody CreateAccountRequestDTO requestDTO){
        AccountResponseDTO responseDTO = service.createAccount(requestDTO.getOwnerName());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PostMapping("/{id}/deposite")
    public ResponseEntity<?> depositeBalance(@PathVariable long id, @RequestBody TransactionDTO requestDto){
    Transaction responseDto = service.depositeBalance(id,requestDto.getBalance());
    return ResponseEntity.status(HttpStatus.OK).body(responseDto);
}

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<?> withdrawBalance(@PathVariable long id, @RequestBody TransactionDTO requestDto){
        Transaction responseDto = service.withdrawBalance(id,requestDto.getBalance());
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccountDetails(@PathVariable long id){
        AccountResponseDTO responseDto = service.getAccountDetails(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }


}
