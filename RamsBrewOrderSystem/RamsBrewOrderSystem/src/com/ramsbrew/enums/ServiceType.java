package com.ramsbrew.enums;

public enum ServiceType {
    DINE_IN("Dine In"),
    TAKEOUT("Takeout"),
    MOBILE_ORDER("Mobile Order");

    private final String label;

    ServiceType(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
