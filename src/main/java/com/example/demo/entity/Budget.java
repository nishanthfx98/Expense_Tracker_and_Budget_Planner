    package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "budgets")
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
    
    public Budget() {}
    
    public Budget(String category, Double budgetLimit, User user) {
        this.category = category;
        this.budgetLimit = budgetLimit;
        this.user = user;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Double getBudgetLimit() { return budgetLimit; }
    public void setBudgetLimit(Double budgetLimit) { this.budgetLimit = budgetLimit; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}