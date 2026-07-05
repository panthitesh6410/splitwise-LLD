package com.system.splitwise.services;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class BalanceManager {

    private Map<String, Map<String, Double>> balanceMap;    // userId->{groupId, amount(+ve/-ve)}

    public BalanceManager(){
        balanceMap = new HashMap<String, Map<String, Double>>();
    }

    public void addBalance(String userId, String groupId, double amount){
        if(!balanceMap.containsKey(userId)){
            balanceMap.put(userId, new HashMap<String, Double>());
        }
        balanceMap.get(userId).put(groupId, amount);
    }

    public void subtractBalance(String userId, String groupId, double amount){
        if(!balanceMap.containsKey(userId)){
            throw new IllegalArgumentException("User Balance doesn't exist");
        }
        balanceMap.get(userId).put(groupId, balanceMap.get(userId).get(groupId) - amount);
    }

    public double getBalanceForUserAndGroup(String userId, String groupId){
        if(!balanceMap.containsKey(userId)){
            throw new IllegalArgumentException("User Balance doesn't exist");
        }
        return balanceMap.get(userId).get(groupId);
    }

    public double getTotalBalanceForUser(String userId){
        if(!balanceMap.containsKey(userId)){
            throw new IllegalArgumentException("User Balance doesn't exist");
        }
        double totalBalance = 0.0;
        for(Map.Entry<String, Double> entry : balanceMap.get(userId).entrySet()){
            totalBalance += entry.getValue();
        }
        return totalBalance;
    }


}


