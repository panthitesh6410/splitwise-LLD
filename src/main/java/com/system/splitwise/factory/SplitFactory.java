package com.system.splitwise.factory;

import com.system.splitwise.enums.SplitType;
import com.system.splitwise.strategy.ISplitCalculator;
import org.springframework.stereotype.Component;

@Component
public class SplitFactory {
    public static ISplitCalculator getSplitType(SplitType type){
        switch (type){
            case EQUAL:
                return new com.system.splitwise.strategy.EqualSplitCalculator();
            case PERCENT:
                return new com.system.splitwise.strategy.PercentSplitCalculator();
            case EXACT:
                return new com.system.splitwise.strategy.ExactSplitCalculator();
            default:
                throw new IllegalArgumentException("Invalid split type");
        }
    }
}
