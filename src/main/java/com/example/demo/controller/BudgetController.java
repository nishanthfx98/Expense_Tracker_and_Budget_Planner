package com.example.demo.controller;

import com.example.demo.entity.Budget;
import com.example.demo.entity.User;
import com.example.demo.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@Controller
public class BudgetController {
    
    @Autowired
    private BudgetService budgetService;
    
    @GetMapping("/budget")
    public String budgetPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Budget> budgets = budgetService.getBudgetsByUser(user);
        Map<String, Double> categoryExpenses = budgetService.getCategoryExpenses(user);
        
        model.addAttribute("budgets", budgets);
        model.addAttribute("categoryExpenses", categoryExpenses);
        model.addAttribute("user", user);
        model.addAttribute("newBudget", new Budget());
        model.addAttribute("budgetService", budgetService);
        
        return "budget";
    }
    
    @PostMapping("/budget/add")
    public String addBudget(@ModelAttribute Budget budget, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Budget existing = budgetService.findByUserAndCategory(user, budget.getCategory());
        if (existing != null) {
            existing.setBudgetLimit(budget.getBudgetLimit());
            budgetService.saveBudget(existing);
        } else {
            budget.setUser(user);
            budgetService.saveBudget(budget);
        }
        
        return "redirect:/budget";
    }
    
    @GetMapping("/budget/delete/{id}")
    public String deleteBudget(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        budgetService.deleteBudget(id);
        return "redirect:/budget";
    }
}