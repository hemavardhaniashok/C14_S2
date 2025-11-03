package com.example.C14_S2.service;

import com.example.C14_S2.domain.Customer;
import java.util.List;

public interface ICustomerService {
    Customer addCustomer(Customer customer);
    boolean deleteCustomer(String customerId);
    List<Customer> getAllCustomers();
    List<Customer> getSamsungCustomers();
}

