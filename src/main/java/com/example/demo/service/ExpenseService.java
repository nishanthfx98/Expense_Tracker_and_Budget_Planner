package com.example.demo.service;

import com.example.demo.entity.Expense;
import com.example.demo.entity.User;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    
    public List<Expense> getExpensesByUser(User user) {
        return expenseRepository.findByUserOrderByDateDesc(user);
    }
    
    public Double getTotalExpenses(User user) {
        Double total = expenseRepository.getTotalExpensesByUser(user);
        return total != null ? total : 0.0;
    }
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
    
    public Expense findById(Long id) {
        return expenseRepository.findById(id).orElse(null);
    }
}