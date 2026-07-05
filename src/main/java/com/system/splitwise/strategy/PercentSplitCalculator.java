package com.system.splitwise.strategy;

import org.springframework.stereotype.Service;

@Service
public class PercentSplitCalculator implements ISplitCalculator{
    @Override
    public double[] calculateSplit(double amount, int noOfPeople, double[] args) {
        double[] splitAmounts = new double[noOfPeople];
        for(int i=0; i<noOfPeople; i++){
            splitAmounts[i] = (amount * args[i]) / 100;
        }
        return splitAmounts;
    }

}
// 3 - 10%, 40%, 50%