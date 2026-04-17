package com.crm.crm_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId; // link to customer

    private Double amount;

    private String status; 
    // Proposal, Negotiation, Closed-Won, Closed-Lost

    private String date;

    private String assignedTo; // logged-in user
}