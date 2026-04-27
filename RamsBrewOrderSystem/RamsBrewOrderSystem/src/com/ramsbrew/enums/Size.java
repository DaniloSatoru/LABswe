package com.ramsbrew.enums;

public enum Size {
    SMALL("Small", 0.00),
    MEDIUM("Medium", 0.50),
    LARGE("Large", 1.00);

    private final String label;
    private final double priceAdder;

    Size(String label, double priceAdder) {
        this.label = label;
        this.priceAdder = priceAdder;
    }

    public String getLabel()       { return label; }
    public double getPriceAdder()  { return priceAdder; }

    @Override
    public String toString() { return label; }
}
