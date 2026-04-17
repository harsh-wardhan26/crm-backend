package com.crm.crm_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private String dueDate; // keep simple (String)

    private String priority; // Low, Medium, High

    private String status; // Open, In Progress, Completed

    private String assignedTo; // logged-in user email
}