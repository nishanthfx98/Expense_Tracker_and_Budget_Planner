package com.example.demo.repository;

import com.example.demo.entity.Income;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
    List<Income> findByUserOrderByDateDesc(User user);
    
    @Query("SELECT SUM(i.amount) FROM Income i WHERE i.user = ?1")
    Double getTotalIncomeByUser(User user);
}