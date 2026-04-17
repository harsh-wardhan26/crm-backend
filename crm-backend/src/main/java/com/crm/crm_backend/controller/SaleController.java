package com.crm.crm_backend.controller;

import com.crm.crm_backend.model.Sale;
import com.crm.crm_backend.service.SaleService;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    // CREATE
    @PostMapping
    public Sale createSale(@RequestBody Sale sale,
                           HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");

        return saleService.createSale(sale, userEmail);
    }

    // GET ALL
    @GetMapping
    public List<Sale> getAllSales(HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");
        String role = (String) request.getAttribute("userRole");

        return saleService.getAllSales(userEmail, role);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Sale getSaleById(@PathVariable Long id) {
        return saleService.getSaleById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Sale updateSale(@PathVariable Long id,
                           @RequestBody Sale sale) {
        return saleService.updateSale(id, sale);
    }
}