package org.example.aifinance.service;

import org.example.aifinance.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {
    @Autowired
    private ExpenseRepository expenseRepository;

    public Map<String, Double> getCategoryTotals() {
        List<Object[]> results = expenseRepository.getSumByWeight();
        Map<String, Double> totals = new HashMap<>();

        for (Object[] result : results) {
            // Only add to map if the category (result[0]) is not null
            if (result[0] != null) {
                String category = (String) result[0];
                Double sum = (Double) result[1];
                totals.put(category, sum != null ? sum : 0.0);
            }
        }
        return totals;
    }
}
