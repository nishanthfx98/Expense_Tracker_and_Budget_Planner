package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "goals")
@Data
@NoArgsConstructor
public class Goal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String goalName;
    
    @NotNull
    @Positive
    private Double targetAmount;
    
    private Double currentAmount = 0.0;
    
    @NotNull
    private LocalDate targetDate;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    public Goal(String goalName, Double targetAmount, LocalDate targetDate, User user) {
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.targetDate = targetDate;
        this.user = user;
        this.currentAmount = 0.0;
    }
}