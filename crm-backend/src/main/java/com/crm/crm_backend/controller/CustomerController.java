package com.crm.crm_backend.controller;

import com.crm.crm_backend.model.Customer;
import com.crm.crm_backend.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer,
                                   HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");

        return customerService.createCustomer(customer, userEmail);
    }

    // 🔥 ROLE-BASED GET
    @GetMapping
    public List<Customer> getAllCustomers(HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");
        String role = (String) request.getAttribute("userRole");

        return customerService.getAllCustomers(userEmail, role);
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,
                                   @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Customer deleted successfully";
    }
}