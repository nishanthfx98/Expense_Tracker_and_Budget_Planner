package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String category;
    
    @NotNull
    @Positive
    private Double budgetLimit;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    public Budget(String category, Double budgetLimit, User user) {
        this.category = category;
        this.budgetLimit = budgetLimit;
        this.user = user;
    }
}