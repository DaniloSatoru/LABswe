package com.ramsbrew.builder;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.beverages.Latte;
import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

public class LatteBuilder implements BeverageBuilder {

    private Size      size      = Size.MEDIUM;
    private Milk      milk      = Milk.WHOLE;
    private Sweetener sweetener = Sweetener.NONE;
    private boolean   isIced    = false;
    private int       shots     = 2;

    @Override
    public LatteBuilder setSize(Size size) {
        this.size = size;
        return this;
    }

    @Override
    public LatteBuilder setMilk(Milk milk) {
        this.milk = milk;
        return this;
    }

    @Override
    public LatteBuilder setSweetener(Sweetener sweetener) {
        this.sweetener = sweetener;
        return this;
    }

    @Override
    public LatteBuilder setIced(boolean isIced) {
        this.isIced = isIced;
        return this;
    }

    /** Espresso shots — valid values: 1, 2, 3 */
    public LatteBuilder setShots(int shots) {
        if (shots >= 1 && shots <= 3) this.shots = shots;
        return this;
    }

    @Override
    public Beverage build() {
        return new Latte(size, milk, sweetener, isIced, shots);
    }
}
