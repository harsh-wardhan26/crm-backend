package com.crm.crm_backend.service;

import com.crm.crm_backend.model.Sale;
import com.crm.crm_backend.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    // CREATE
    public Sale createSale(Sale sale, String userEmail) {
        sale.setAssignedTo(userEmail);
        return saleRepository.save(sale);
    }

    // GET ALL (ROLE-BASED)
    public List<Sale> getAllSales(String userEmail, String role) {

        List<Sale> allSales = saleRepository.findAll();

        if ("ADMIN".equalsIgnoreCase(role)) {
            return allSales;
        }

        return allSales.stream()
                .filter(s -> userEmail.equals(s.getAssignedTo()))
                .collect(Collectors.toList());
    }

    // GET BY ID
    public Sale getSaleById(Long id) {
        return saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));
    }

    // UPDATE
    public Sale updateSale(Long id, Sale updatedSale) {

        Sale sale = getSaleById(id);

        sale.setCustomerId(updatedSale.getCustomerId());
        sale.setAmount(updatedSale.getAmount());
        sale.setStatus(updatedSale.getStatus());
        sale.setDate(updatedSale.getDate());

        return saleRepository.save(sale);
    }
}