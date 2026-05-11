package org.example.aifinance.repository;


import org.example.aifinance.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * The @Repository annotation tells Spring this is a Data Access layer.
 * JpaRepository<Expense, Long> means:
 * - Expense: The entity this repository manages.
 * - Long: The type of the ID (primary key) in the Expense entity.
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // No code needed here! Spring generates the logic for
    // save(), findAll(), findById(), and delete() automatically.
}