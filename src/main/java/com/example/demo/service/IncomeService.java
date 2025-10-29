package com.example.demo.service;

import com.example.demo.entity.Income;
import com.example.demo.entity.User;
import com.example.demo.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    public Income saveIncome(Income income) {
        return incomeRepository.save(income);
    }
    
    public List<Income> getIncomesByUser(User user) {
        return incomeRepository.findByUserOrderByDateDesc(user);
    }
    
    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }
}