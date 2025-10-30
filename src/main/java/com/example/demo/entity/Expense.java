package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String description;
    
    @NotNull
    @Positive
    private Double amount;
    
    @NotBlank
    private String category;
    
    @NotNull
    private LocalDate date;
    
    @NotBlank
    private String paymentMethod;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    public Expense(String description, Double amount, String category, LocalDate date, String paymentMethod, User user) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.paymentMethod = paymentMethod;
        this.user = user;
    }
}