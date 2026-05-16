package com.example.baitap02.controller;

import com.example.baitap02.model.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private List<Customer> customers = new ArrayList<>();

    private AtomicLong nextId = new AtomicLong(1);

    // =========================
    // GET ALL CUSTOMERS
    // =========================
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customers;
    }

    // =========================
    // CREATE CUSTOMER - POST
    // =========================
    @PostMapping
    public ResponseEntity<Customer> createCustomer(
            @RequestBody Customer customer) {

        customer.setId(nextId.getAndIncrement());

        customers.add(customer);

        return new ResponseEntity<>(customer, HttpStatus.CREATED);
    }

    // =========================
    // UPDATE CUSTOMER - PUT
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer) {

        Optional<Customer> existingCustomer = customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        // Nếu không tồn tại -> 404
        if (existingCustomer.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Customer updatedCustomer = existingCustomer.get();

        updatedCustomer.setName(customer.getName());
        updatedCustomer.setEmail(customer.getEmail());

        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    // =========================
    // GET CUSTOMER BY ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable Long id) {

        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(customer ->
                        new ResponseEntity<>(customer, HttpStatus.OK))
                .orElse(
                        new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}