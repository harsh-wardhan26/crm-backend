package com.crm.crm_backend.service;

import com.crm.crm_backend.model.Customer;
import com.crm.crm_backend.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // CREATE
    public Customer createCustomer(Customer customer, String userEmail) {
        customer.setAssignedTo(userEmail);
        return customerRepository.save(customer);
    }

    // 🔥 GET ALL (ROLE-BASED)
    public List<Customer> getAllCustomers(String userEmail, String role) {

        List<Customer> allCustomers = customerRepository.findAll();

        // Admin → see all
        if ("ADMIN".equalsIgnoreCase(role)) {
            return allCustomers;
        }

        // Sales → only their customers
        return allCustomers;
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer customer = getCustomerById(id);

        customer.setName(updatedCustomer.getName());
        customer.setEmail(updatedCustomer.getEmail());
        customer.setPhone(updatedCustomer.getPhone());
        customer.setCompany(updatedCustomer.getCompany());
        customer.setAddress(updatedCustomer.getAddress());
        customer.setNotes(updatedCustomer.getNotes());

        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}