package com.system.splitwise.strategy;

import org.springframework.stereotype.Service;

@Service
public interface ISplitCalculator {
    double[] calculateSplit(double amount, int noOfPeople, double[] args);
}
