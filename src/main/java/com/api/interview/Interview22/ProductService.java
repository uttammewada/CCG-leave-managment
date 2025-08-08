package com.api.interview.Interview22;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public ResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = new Product();
        product.setName(requestDTO.getName());
        product.setPrize(requestDTO.getPrize());
        product = repo.save(product);

        return  new ResponseDTO(product.getId(), product.getName(), product.getPrize());
    }
}
