package com.example.demo.controller;

import com.example.demo.entity.Income;
import com.example.demo.entity.User;
import com.example.demo.service.AnalyticsService;
import com.example.demo.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class AnalyticsController {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    @Autowired
    private IncomeService incomeService;
    
    @GetMapping("/analytics")
    public String analyticsPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Map<String, Double> categoryExpenses = analyticsService.getCategoryWiseExpenses(user);
        Double totalExpenses = analyticsService.getTotalExpenses(user);
        Double totalIncome = analyticsService.getTotalIncome(user);
        Double totalSavings = analyticsService.getTotalSavings(user);
        Double goalsSaved = analyticsService.getTotalGoalsSaved(user);
        String topCategory = analyticsService.getTopSpendingCategory(user);
        String financialStatus = analyticsService.getFinancialStatus(user);
        List<Income> incomes = incomeService.getIncomesByUser(user);
        
        model.addAttribute("categoryExpenses", categoryExpenses);
        model.addAttribute("totalExpenses", totalExpenses);
        model.addAttribute("totalIncome", totalIncome);
        model.addAttribute("totalSavings", totalSavings);
        model.addAttribute("goalsSaved", goalsSaved);
        model.addAttribute("topCategory", topCategory);
        model.addAttribute("financialStatus", financialStatus);
        model.addAttribute("incomes", incomes);
        model.addAttribute("newIncome", new Income());
        model.addAttribute("user", user);
        
        return "analytics";
    }
    
    @PostMapping("/income/add")
    public String addIncome(@ModelAttribute Income income, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        income.setUser(user);
        if (income.getDate() == null) {
            income.setDate(LocalDate.now());
        }
        incomeService.saveIncome(income);
        
        return "redirect:/analytics";
    }
    
    @GetMapping("/income/delete/{id}")
    public String deleteIncome(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        incomeService.deleteIncome(id);
        return "redirect:/analytics";
    }
}