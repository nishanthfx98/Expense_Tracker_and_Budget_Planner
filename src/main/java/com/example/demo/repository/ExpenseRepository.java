package com.example.demo.repository;

import com.example.demo.entity.Expense;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserOrderByDateDesc(User user);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user = ?1")
    Double getTotalExpensesByUser(User user);
    
    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.user = ?1 GROUP BY e.category")
    List<Object[]> getExpensesByCategory(User user);
    
    @Query("SELECT e FROM Expense e WHERE e.user = ?1 AND YEAR(e.date) = ?2 AND MONTH(e.date) = ?3 ORDER BY e.date DESC")
    List<Expense> findByUserAndYearAndMonthOrderByDateDesc(User user, int year, int month);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user = ?1 AND YEAR(e.date) = ?2 AND MONTH(e.date) = ?3")
    Double getTotalExpensesByUserAndYearAndMonth(User user, int year, int month);
    
    @Query("SELECT e FROM Expense e WHERE e.user = ?1 AND YEAR(e.date) = ?2 ORDER BY e.date DESC")
    List<Expense> findByUserAndYearOrderByDateDesc(User user, int year);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user = ?1 AND YEAR(e.date) = ?2")
    Double getTotalExpensesByUserAndYear(User user, int year);
    
    @Query("SELECT e FROM Expense e WHERE e.user = ?1 AND MONTH(e.date) = ?2 ORDER BY e.date DESC")
    List<Expense> findByUserAndMonthOrderByDateDesc(User user, int month);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user = ?1 AND MONTH(e.date) = ?2")
    Double getTotalExpensesByUserAndMonth(User user, int month);
    
    @Query("SELECT MONTH(e.date), SUM(e.amount) FROM Expense e WHERE e.user = ?1 AND YEAR(e.date) = ?2 GROUP BY MONTH(e.date) ORDER BY MONTH(e.date)")
    List<Object[]> getMonthlyTotalsByUserAndYear(User user, int year);
}