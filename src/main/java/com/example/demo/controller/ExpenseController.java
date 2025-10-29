package com.example.demo.controller;

import com.example.demo.entity.Expense;
import com.example.demo.entity.User;
import com.example.demo.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;

@Controller
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model, 
                          @RequestParam(required = false) Integer year,
                          @RequestParam(required = false) Integer month) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Expense> expenses;
        Double totalExpenses;
        
        if (year != null && month != null) {
            expenses = expenseService.getExpensesByUserAndMonth(user, year, month);
            totalExpenses = expenseService.getTotalExpensesByMonth(user, year, month);
        } else if (year != null) {
            expenses = expenseService.getExpensesByUserAndYear(user, year);
            totalExpenses = expenseService.getTotalExpensesByYear(user, year);
        } else if (month != null) {
            expenses = expenseService.getExpensesByUserAndMonthOnly(user, month);
            totalExpenses = expenseService.getTotalExpensesByMonthOnly(user, month);
        } else {
            expenses = expenseService.getExpensesByUser(user);
            totalExpenses = expenseService.getTotalExpenses(user);
        }
        
        // Get monthly totals for current year
        int currentYear = year != null ? year : java.time.LocalDate.now().getYear();
        List<Object[]> monthlyTotals = expenseService.getMonthlyTotals(user, currentYear);
        
        model.addAttribute("expenses", expenses);
        model.addAttribute("totalExpenses", totalExpenses);
        model.addAttribute("user", user);
        model.addAttribute("newExpense", new Expense());
        model.addAttribute("selectedYear", year);
        model.addAttribute("selectedMonth", month);
        model.addAttribute("monthlyTotals", monthlyTotals);
        model.addAttribute("currentYear", currentYear);
        
        return "dashboard";
    }
    
    @PostMapping("/expense/add")
    public String addExpense(@ModelAttribute Expense expense, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        expense.setUser(user);
        if (expense.getDate() == null) {
            expense.setDate(LocalDate.now());
        }
        expenseService.saveExpense(expense);
        
        return "redirect:/dashboard";
    }
    
    @GetMapping("/expense/edit/{id}")
    public String editExpense(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Expense expense = expenseService.findById(id);
        if (expense == null || !expense.getUser().getId().equals(user.getId())) {
            return "redirect:/dashboard";
        }
        
        model.addAttribute("expense", expense);
        return "edit-expense";
    }
    
    @PostMapping("/expense/update")
    public String updateExpense(@ModelAttribute Expense expense, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        expense.setUser(user);
        expenseService.saveExpense(expense);
        return "redirect:/dashboard";
    }
    
    @GetMapping("/expense/delete/{id}")
    public String deleteExpense(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        expenseService.deleteExpense(id);
        return "redirect:/dashboard";
    }
}