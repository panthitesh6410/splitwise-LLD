package com.system.splitwise.entities;

import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
public class Group {
    private String groupId;
    private String groupName;
    private List<String> members;
    private List<String> expenses;
    private BalanceSheet balanceSheet;


    public Group(String groupName, List<String> members) {
        this.groupId = UUID.randomUUID().toString();
        this.groupName = groupName;
        this.members = members;
        this.balanceSheet = new BalanceSheet();
    }

    public void addUser(String userId) {
        this.members.add(userId);
    }

    public void removeUser(String userId) {
        this.members.remove(userId);
    }

    public void addExpense(Expense expense) {
        this.expenses.add(expense.getExpenseId());
        for(String user: this.members) {
            this.balanceSheet.updateBalanceSheet(expense.getPaidBy(), user, expense.getAmount());
        }
    }

    public Map<String, Double> getBalanceForUser(String userId) {
        if(this.members.contains(userId)) {
            return this.balanceSheet.getBalanceForUser(userId);
        }
        throw new RuntimeException("User not found in this group!");
    }

}
