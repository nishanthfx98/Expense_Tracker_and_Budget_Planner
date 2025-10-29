package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.ExpenseRepository;
import com.example.demo.repository.IncomeRepository;
import com.example.demo.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    @Autowired
    private GoalRepository goalRepository;
    
    public Map<String, Double> getCategoryWiseExpenses(User user) {
        List<Object[]> results = expenseRepository.getExpensesByCategory(user);
        Map<String, Double> categoryExpenses = new HashMap<>();
        
        for (Object[] result : results) {
            String category = (String) result[0];
            Double amount = (Double) result[1];
            categoryExpenses.put(category, amount);
        }
        
        return categoryExpenses;
    }
    
    public Double getTotalExpenses(User user) {
        Double total = expenseRepository.getTotalExpensesByUser(user);
        return total != null ? total : 0.0;
    }
    
    public String getTopSpendingCategory(User user) {
        Map<String, Double> categoryExpenses = getCategoryWiseExpenses(user);
        String topCategory = "None";
        Double maxAmount = 0.0;
        
        for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
            if (entry.getValue() > maxAmount) {
                maxAmount = entry.getValue();
                topCategory = entry.getKey();
            }
        }
        
        return topCategory;
    }
    
    public Double getTotalIncome(User user) {
        Double total = incomeRepository.getTotalIncomeByUser(user);
        return total != null ? total : 0.0;
    }
    
    public Double getTotalSavings(User user) {
        return getTotalIncome(user) - getTotalExpenses(user);
    }
    
    public Double getTotalGoalsSaved(User user) {
        return goalRepository.findByUser(user).stream()
                .mapToDouble(goal -> goal.getCurrentAmount())
                .sum();
    }
    
    public String getFinancialStatus(User user) {
        Double savings = getTotalSavings(user);
        if (savings > 0) return "Saving Money";
        else if (savings == 0) return "Breaking Even";
        else return "Overspending";
    }
}