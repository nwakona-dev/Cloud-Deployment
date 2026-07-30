package com.example.deployment.controller;

import com.example.deployment.entity.Customer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping
    public List<Customer> getAllCustomers() {

        return Arrays.asList(
                new Customer(1, "John Doe", "123 Main St"),
                new Customer(2, "Jane Smith", "456 Elm St"),
                new Customer(3, "Bob Johnson", "789 Oak St")
        );
    }
}
