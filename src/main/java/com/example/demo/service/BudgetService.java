package com.example.demo.service;

import com.example.demo.entity.Budget;
import com.example.demo.entity.User;
import com.example.demo.repository.BudgetRepository;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Service
public class BudgetService {
    
    @Autowired
    private BudgetRepository budgetRepository;
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Budget saveBudget(Budget budget) {
        return budgetRepository.save(budget);
    }
    
    public List<Budget> getBudgetsByUser(User user) {
        return budgetRepository.findByUser(user);
    }
    
    public Budget findByUserAndCategory(User user, String category) {
        return budgetRepository.findByUserAndCategory(user, category).orElse(null);
    }
    
    public void deleteBudget(Long id) {
        budgetRepository.deleteById(id);
    }
    
    public Map<String, Double> getCategoryExpenses(User user) {
        List<Object[]> results = expenseRepository.getExpensesByCategory(user);
        Map<String, Double> categoryExpenses = new HashMap<>();
        
        for (Object[] result : results) {
            String category = (String) result[0];
            Double amount = (Double) result[1];
            categoryExpenses.put(category, amount);
        }
        
        return categoryExpenses;
    }
    
    public boolean isOverBudget(Budget budget, Double spent) {
        return spent > budget.getBudgetLimit();
    }
    
    public boolean isNearBudget(Budget budget, Double spent) {
        return spent > (budget.getBudgetLimit() * 0.8);
    }
}