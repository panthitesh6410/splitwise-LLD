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
        this.expenses = new java.util.ArrayList<>();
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
        for(String participant: expense.getParticipants().keySet()) {
            double amountOwed = expense.getParticipants().get(participant);
            if(amountOwed > 0 && !participant.equals(expense.getPaidBy())) {
                this.balanceSheet.updateBalanceSheet(participant, expense.getPaidBy(), amountOwed);
            }
        }
    }

    public Map<String, Double> getBalanceForUser(String userId) {
        if(this.members.contains(userId)) {
            return this.balanceSheet.getBalanceForUser(userId);
        }
        throw new RuntimeException("User not found in this group!");
    }

}
