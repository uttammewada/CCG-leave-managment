package com.api.interview.Interview22;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/create")
    public ResponseEntity<?>  createProduct(@RequestBody ProductRequestDTO requestDTO){
        ResponseDTO response = service.createProduct(requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
