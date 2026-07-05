package com.system.splitwise.entities;

import com.system.splitwise.enums.Currency;
import com.system.splitwise.enums.ExpenseStatus;
import com.system.splitwise.enums.SplitType;
import com.system.splitwise.factory.SplitFactory;
import com.system.splitwise.strategy.ISplitCalculator;
import lombok.Data;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class Expense {
    private String expenseId;
    private String expenseName;
    private String expenseDescription;
    private ExpenseStatus expenseStatus;
    private Currency expenseCurrency;
    private double amount;
    private String paidBy;
    private Map<String, Double> participants;
    private Timestamp expenseDate;
    private SplitType splitType;

    public Expense(String expenseName, double amount, String paidBy, List<String> participantList, Currency expenseCurrency, SplitType splitType)
    {
        this(expenseName, amount, paidBy, participantList, expenseCurrency, splitType, new double[0]);
    }

    public Expense(String expenseName, double amount, String paidBy, List<String> participantList, Currency expenseCurrency, SplitType splitType, double[] splitValues)
    {
        this.expenseId = UUID.randomUUID().toString();
        this.expenseName = expenseName;
        this.amount = amount;
        this.paidBy = paidBy;
        this.expenseCurrency = expenseCurrency;
        this.splitType = splitType;
        this.participants = new ConcurrentHashMap<>();
        this.expenseDate = new Timestamp(System.currentTimeMillis());
        calculateParticipantsOwesBySplitType(splitType, participantList, splitValues);
    }

    private void calculateParticipantsOwesBySplitType(SplitType splitType, List<String> participantList, double[] splitValues) {
        ISplitCalculator splitCalculator = SplitFactory.getSplitType(splitType);
        double[] splits = splitCalculator.calculateSplit(amount, participantList.size(), splitValues);
        for(int i=0; i<participantList.size(); i++){
            participants.put(participantList.get(i), splits[i]);
        }
    }

    public void settleExpense(String owesuserId){
        participants.put(owesuserId, 0.0);
    }

}
