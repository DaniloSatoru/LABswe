package com.ramsbrew.builder;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.beverages.Tea;
import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

public class TeaBuilder implements BeverageBuilder {

    private Size      size      = Size.MEDIUM;
    private Milk      milk      = Milk.NONE;
    private Sweetener sweetener = Sweetener.NONE;
    private boolean   isIced    = false;

    @Override
    public TeaBuilder setSize(Size size) {
        this.size = size;
        return this;
    }

    @Override
    public TeaBuilder setMilk(Milk milk) {
        this.milk = milk;
        return this;
    }

    @Override
    public TeaBuilder setSweetener(Sweetener sweetener) {
        this.sweetener = sweetener;
        return this;
    }

    @Override
    public TeaBuilder setIced(boolean isIced) {
        this.isIced = isIced;
        return this;
    }

    @Override
    public Beverage build() {
        return new Tea(size, milk, sweetener, isIced);
    }
}
