package com.ramsbrew.beverages;

import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

public class Cappuccino extends Beverage {

    public static final double BASE_PRICE = 4.00;

    private final int shots;

    public Cappuccino(Size size, Milk milk, Sweetener sweetener, int shots) {
        // Cappuccino is traditionally served hot only
        super("Cappuccino", size, milk, sweetener, false, BASE_PRICE);
        this.shots = (shots >= 1 && shots <= 3) ? shots : 2;
    }

    public int getShots() { return shots; }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        if (size != null) sb.append(size).append(" ");
        sb.append("Cappuccino");
        sb.append(", ").append(shots).append(shots == 1 ? " shot" : " shots");
        if (milk != null && milk != Milk.NONE)
            sb.append(", ").append(milk);
        if (sweetener != null && sweetener != Sweetener.NONE)
            sb.append(", ").append(sweetener);
        return sb.toString();
    }
}
