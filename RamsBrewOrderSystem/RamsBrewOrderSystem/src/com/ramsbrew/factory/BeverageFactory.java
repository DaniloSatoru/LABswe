package com.ramsbrew.factory;

import com.ramsbrew.builder.*;
import com.ramsbrew.enums.BeverageType;


public class BeverageFactory {


    public static BeverageBuilder createBeverage(BeverageType type) {
        switch (type) {
            case COFFEE:      return new CoffeeBuilder();
            case LATTE:       return new LatteBuilder();
            case CAPPUCCINO:  return new CappuccinoBuilder();
            case TEA:         return new TeaBuilder();
            default:
                throw new IllegalArgumentException("Unknown beverage type: " + type);
        }
    }
}
