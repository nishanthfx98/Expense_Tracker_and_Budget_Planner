package com.example.demo.service;

import com.example.demo.entity.Goal;
import com.example.demo.entity.User;
import com.example.demo.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GoalService {
    
    @Autowired
    private GoalRepository goalRepository;
    
    public Goal saveGoal(Goal goal) {
        return goalRepository.save(goal);
    }
    
    public List<Goal> getGoalsByUser(User user) {
        return goalRepository.findByUser(user);
    }
    
    public Goal findById(Long id) {
        return goalRepository.findById(id).orElse(null);
    }
    
    public void deleteGoal(Long id) {
        goalRepository.deleteById(id);
    }
    
    public double getProgressPercentage(Goal goal) {
        return (goal.getCurrentAmount() / goal.getTargetAmount()) * 100;
    }
}