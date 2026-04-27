package com.ramsbrew.beverages;

import com.ramsbrew.enums.Milk;
import com.ramsbrew.enums.Size;
import com.ramsbrew.enums.Sweetener;


public abstract class Beverage {

    protected String  name;
    protected Size    size;
    protected Milk    milk;
    protected Sweetener sweetener;
    protected boolean isIced;
    protected double  basePrice;

    // Constructor used by concrete subclasses
    protected Beverage(String name, Size size, Milk milk,
                       Sweetener sweetener, boolean isIced, double basePrice) {
        this.name       = name;
        this.size       = size;
        this.milk       = milk;
        this.sweetener  = sweetener;
        this.isIced     = isIced;
        this.basePrice  = basePrice;
    }


    public abstract String getDescription();

    public double getPrice() {
        return basePrice + (size != null ? size.getPriceAdder() : 0);
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String    getName()      { return name; }
    public Size      getSize()      { return size; }
    public Milk      getMilk()      { return milk; }
    public Sweetener getSweetener() { return sweetener; }
    public boolean   isIced()       { return isIced; }

    @Override
    public String toString() {
        return String.format("%-28s $%.2f", getDescription(), getPrice());
    }
}
