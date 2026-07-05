package com.system.splitwise.services;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BalanceManager {

    private Map<String, Map<String, Map<String, Double>>> balanceMap;    // groupId->{userId->{payeeId, amount}}

    public BalanceManager(){
        balanceMap = new ConcurrentHashMap<>();
    }

    public void addBalance(String groupId, String userId, String payeeId, double amount){
        balanceMap.putIfAbsent(groupId, new ConcurrentHashMap<>());
        balanceMap.get(groupId).putIfAbsent(userId, new ConcurrentHashMap<>());
        
        double currentBalance = balanceMap.get(groupId).get(userId).getOrDefault(payeeId, 0.0);
        balanceMap.get(groupId).get(userId).put(payeeId, currentBalance + amount);
    }

    public void subtractBalance(String groupId, String userId, String payeeId, double amount){
        balanceMap.putIfAbsent(groupId, new ConcurrentHashMap<>());
        balanceMap.get(groupId).putIfAbsent(userId, new ConcurrentHashMap<>());
        
        double currentBalance = balanceMap.get(groupId).get(userId).getOrDefault(payeeId, 0.0);
        balanceMap.get(groupId).get(userId).put(payeeId, currentBalance - amount);
    }

    public Map<String, Double> getBalanceForUserInGroup(String groupId, String userId){
        if(!balanceMap.containsKey(groupId) || !balanceMap.get(groupId).containsKey(userId)){
            return new HashMap<>();
        }
        return balanceMap.get(groupId).get(userId);
    }

    public double getTotalBalanceForUserInGroup(String groupId, String userId){
        Map<String, Double> userBalance = getBalanceForUserInGroup(groupId, userId);
        return userBalance.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public void settleBalance(String groupId, String userId, String payeeId, double amount){
        subtractBalance(groupId, userId, payeeId, amount);
    }

}


