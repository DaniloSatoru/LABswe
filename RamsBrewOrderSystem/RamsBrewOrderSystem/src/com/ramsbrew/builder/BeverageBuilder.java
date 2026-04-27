package com.ramsbrew.builder;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;

/**
 * BeverageBuilder — interface for the Builder design pattern.
 * Each concrete builder is responsible for assembling one beverage type.
 * Methods return the builder itself to support fluent chaining.
 */
public interface BeverageBuilder {

    BeverageBuilder setSize(Size size);

    BeverageBuilder setMilk(Milk milk);

    BeverageBuilder setSweetener(Sweetener sweetener);

    BeverageBuilder setIced(boolean isIced);

    /** Terminal operation — assembles and returns the finished Beverage. */
    Beverage build();
}
