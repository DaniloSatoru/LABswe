package com.ramsbrew.beverages;

import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

public class Coffee extends Beverage {

    public static final double BASE_PRICE = 2.50;

    public Coffee(Size size, Milk milk, Sweetener sweetener, boolean isIced) {
        super("Coffee", size, milk, sweetener, isIced, BASE_PRICE);
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        if (size != null) sb.append(size).append(" ");
        sb.append(isIced ? "Iced " : "Hot ");
        sb.append("Coffee");
        if (milk != null && milk != Milk.NONE)
            sb.append(", ").append(milk);
        if (sweetener != null && sweetener != Sweetener.NONE)
            sb.append(", ").append(sweetener);
        return sb.toString();
    }
}
