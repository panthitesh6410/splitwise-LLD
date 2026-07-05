package com.system.splitwise.entities;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class BalanceSheet {

    private Map<String, Map<String, Double>> balanceSheet;  // userId->{userId,amount-pending}

    public BalanceSheet() {
        this.balanceSheet = new HashMap<>();
    }

    public void updateBalanceSheet(String paidByUserId, String paidToUserId, double amount) {
        balanceSheet.putIfAbsent(paidByUserId, new HashMap<>());
        balanceSheet.get(paidByUserId).put(paidToUserId, amount);
    }
    public Map<String, Double> getBalanceForUser(String userId) {
        return balanceSheet.getOrDefault(userId, new HashMap<>());
    }
}
