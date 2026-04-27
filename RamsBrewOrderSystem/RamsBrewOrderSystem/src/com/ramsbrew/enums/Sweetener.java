package com.ramsbrew.enums;

public enum Sweetener {
    SUGAR("Sugar"),
    HONEY("Honey"),
    STEVIA("Stevia"),
    NONE("No sweetener");

    private final String label;

    Sweetener(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
