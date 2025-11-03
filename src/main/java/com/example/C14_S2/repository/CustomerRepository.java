package com.example.C14_S2.repository;

import com.example.C14_S2.domain.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    List<Customer> findByCustomerProduct_ProductName(String productName);
}
