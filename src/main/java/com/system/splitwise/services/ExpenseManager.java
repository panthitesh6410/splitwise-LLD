package com.system.splitwise.services;

import com.system.splitwise.entities.Expense;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ExpenseManager {

    private Map<String, Expense> expenseMap;
    private Map<String, String> expenseGroupMap;

    public ExpenseManager() {
        expenseMap = new ConcurrentHashMap<>();
        expenseGroupMap = new ConcurrentHashMap<>();
    }

    public void addExpense(Expense expense, String groupId) {
        expenseMap.put(expense.getExpenseId(), expense);
        expenseGroupMap.put(expense.getExpenseId(), groupId);
    }

    public Expense getExpense(String expenseId) {
        if (expenseMap.containsKey(expenseId)) {
            return expenseMap.get(expenseId);
        }
        throw new RuntimeException("Expense with id " + expenseId + " not found");
    }



}
