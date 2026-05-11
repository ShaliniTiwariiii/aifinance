package org.example.aifinance.controller;

import org.example.aifinance.model.Expense;
import org.example.aifinance.repository.ExpenseRepository;
import org.example.aifinance.service.GeminiService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenceController {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private GeminiService geminiService;

    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return expenseRepository.save(expense);
    }

    @PostMapping("/ask-ai")
    public Expense askAI(@RequestBody Map<String, String> body) {

        String userInput = body.get("text");

        return geminiService.analyzeAndSaveExpense(userInput);
    }
}