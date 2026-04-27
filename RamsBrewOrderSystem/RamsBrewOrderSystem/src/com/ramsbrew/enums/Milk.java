package com.ramsbrew.enums;

public enum Milk {
    WHOLE("Whole milk"),
    SKIM("Skim milk"),
    ALMOND("Almond milk"),
    OAT("Oat milk"),
    SOY("Soy milk"),
    NONE("No milk");

    private final String label;

    Milk(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
