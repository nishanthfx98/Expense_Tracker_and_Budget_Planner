package com.example.demo.controller;

import com.example.demo.entity.Goal;
import com.example.demo.entity.User;
import com.example.demo.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
public class GoalController {
    
    @Autowired
    private GoalService goalService;
    
    @GetMapping("/goals")
    public String goalsPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Goal> goals = goalService.getGoalsByUser(user);
        
        model.addAttribute("goals", goals);
        model.addAttribute("user", user);
        model.addAttribute("newGoal", new Goal());
        model.addAttribute("goalService", goalService);
        
        return "goals";
    }
    
    @PostMapping("/goal/add")
    public String addGoal(@ModelAttribute Goal goal, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        goal.setUser(user);
        if (goal.getCurrentAmount() == null) {
            goal.setCurrentAmount(0.0);
        }
        goalService.saveGoal(goal);
        
        return "redirect:/goals";
    }
    
    @PostMapping("/goal/update/{id}")
    public String updateGoal(@PathVariable Long id, @RequestParam Double amount, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Goal goal = goalService.findById(id);
        if (goal != null && goal.getUser().getId().equals(user.getId())) {
            goal.setCurrentAmount(goal.getCurrentAmount() + amount);
            goalService.saveGoal(goal);
        }
        
        return "redirect:/goals";
    }
    
    @GetMapping("/goal/edit/{id}")
    public String editGoal(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Goal goal = goalService.findById(id);
        if (goal == null || !goal.getUser().getId().equals(user.getId())) {
            return "redirect:/goals";
        }
        
        model.addAttribute("goal", goal);
        return "edit-goal";
    }
    
    @PostMapping("/goal/update-details")
    public String updateGoalDetails(@ModelAttribute Goal goal, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        Goal existingGoal = goalService.findById(goal.getId());
        if (existingGoal != null && existingGoal.getUser().getId().equals(user.getId())) {
            existingGoal.setGoalName(goal.getGoalName());
            existingGoal.setTargetAmount(goal.getTargetAmount());
            existingGoal.setTargetDate(goal.getTargetDate());
            goalService.saveGoal(existingGoal);
        }
        
        return "redirect:/goals";
    }
    
    @GetMapping("/goal/delete/{id}")
    public String deleteGoal(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        goalService.deleteGoal(id);
        return "redirect:/goals";
    }
}