package com.example.C14_S2.controller;

import com.example.C14_S2.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    @Autowired
    private ICustomerService customerService;

    @PostMapping
    public com.example.C14_S2.domain.Customer addCustomer(@RequestBody com.example.C14_S2.domain.Customer customer) {
        return customerService.addCustomer(customer);
    }

    // Controller
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable String id) {
        // ⚠️ The return value (boolean) is ignored here
        customerService.deleteCustomer(id);
    }

    @GetMapping
    public List<com.example.C14_S2.domain.Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/samsung")
    public List<com.example.C14_S2.domain.Customer> getSamsungCustomers() {
        return customerService.getSamsungCustomers();
    }
}
