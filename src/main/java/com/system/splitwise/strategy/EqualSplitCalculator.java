package com.system.splitwise.strategy;

import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class EqualSplitCalculator implements ISplitCalculator {
    @Override
    public double[] calculateSplit(double amount, int noOfPeople, double[] args) {
        double[] splitAmounts = new double[noOfPeople];
        double equalShare = amount / noOfPeople;
        Arrays.fill(splitAmounts, equalShare);
        return splitAmounts;
    }
}
