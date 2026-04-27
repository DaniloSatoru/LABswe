package com.ramsbrew.builder;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.beverages.Cappuccino;
import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

public class CappuccinoBuilder implements BeverageBuilder {

    private Size      size      = Size.MEDIUM;
    private Milk      milk      = Milk.WHOLE;
    private Sweetener sweetener = Sweetener.NONE;
    private int       shots     = 2;

    @Override
    public CappuccinoBuilder setSize(Size size) {
        this.size = size;
        return this;
    }

    @Override
    public CappuccinoBuilder setMilk(Milk milk) {
        this.milk = milk;
        return this;
    }

    @Override
    public CappuccinoBuilder setSweetener(Sweetener sweetener) {
        this.sweetener = sweetener;
        return this;
    }

    /** Cappuccino is traditionally hot — setIced is a no-op here */
    @Override
    public CappuccinoBuilder setIced(boolean isIced) {
        // Cappuccino served hot only — parameter intentionally ignored
        return this;
    }

    public CappuccinoBuilder setShots(int shots) {
        if (shots >= 1 && shots <= 3) this.shots = shots;
        return this;
    }

    @Override
    public Beverage build() {
        return new Cappuccino(size, milk, sweetener, shots);
    }
}
