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
    
    public List<Expense> getExpensesByUserAndMonth(User user, int year, int month) {
        return expenseRepository.findByUserAndYearAndMonthOrderByDateDesc(user, year, month);
    }
    
    public List<Expense> getExpensesByUserAndYear(User user, int year) {
        return expenseRepository.findByUserAndYearOrderByDateDesc(user, year);
    }
    
    public List<Expense> getExpensesByUserAndMonthOnly(User user, int month) {
        return expenseRepository.findByUserAndMonthOrderByDateDesc(user, month);
    }
    
    public Double getTotalExpenses(User user) {
        Double total = expenseRepository.getTotalExpensesByUser(user);
        return total != null ? total : 0.0;
    }
    
    public Double getTotalExpensesByMonth(User user, int year, int month) {
        Double total = expenseRepository.getTotalExpensesByUserAndYearAndMonth(user, year, month);
        return total != null ? total : 0.0;
    }
    
    public Double getTotalExpensesByYear(User user, int year) {
        Double total = expenseRepository.getTotalExpensesByUserAndYear(user, year);
        return total != null ? total : 0.0;
    }
    
    public Double getTotalExpensesByMonthOnly(User user, int month) {
        Double total = expenseRepository.getTotalExpensesByUserAndMonth(user, month);
        return total != null ? total : 0.0;
    }
    
    public List<Object[]> getMonthlyTotals(User user, int year) {
        return expenseRepository.getMonthlyTotalsByUserAndYear(user, year);
    }
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
    
    public Expense findById(Long id) {
        return expenseRepository.findById(id).orElse(null);
    }
}