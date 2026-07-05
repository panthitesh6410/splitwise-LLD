package com.system.splitwise.strategy;

import org.springframework.stereotype.Component;

@Component
public class ExactSplitCalculator implements ISplitCalculator {
    @Override
    public double[] calculateSplit(double amount, int noOfPeople, double[] args) {
        double[] splitAmounts = new double[noOfPeople];
        for(int i=0; i<noOfPeople; i++){
            splitAmounts[i] = args[i];
        }
        return splitAmounts;
    }
}
