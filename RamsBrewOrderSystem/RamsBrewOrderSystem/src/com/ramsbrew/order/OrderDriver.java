package com.ramsbrew.order;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.builder.CappuccinoBuilder;
import com.ramsbrew.builder.LatteBuilder;
import com.ramsbrew.enums.*;
import com.ramsbrew.factory.BeverageFactory;

/**
 * OrderDriver — main/test class for the Ram's Brew Order System.
 *
 * Demonstrates:
 *   • Factory Method  → BeverageFactory.createBeverage(type)
 *   • Builder pattern → fluent step-by-step customization
 *   • Order           → multiple service types
 */
public class OrderDriver {

    public static void main(String[] args) {

        System.out.println("\n=== Ram's Brew Order System — Demo ===\n");

        // ── Order 1 : Dine-In ─────────────────────────────────────────────────
        Order dineIn = new Order(ServiceType.DINE_IN);

        // Hot Coffee, Large, Oat milk, Honey — via Factory + Builder
        Beverage hotCoffee = BeverageFactory.createBeverage(BeverageType.COFFEE)
                .setSize(Size.LARGE)
                .setMilk(Milk.OAT)
                .setSweetener(Sweetener.HONEY)
                .setIced(false)
                .build();
        dineIn.addItem(hotCoffee);

        // Iced Latte, Medium, Almond milk, 3 shots, Stevia — using typed builder
        Beverage icedLatte = ((LatteBuilder) BeverageFactory.createBeverage(BeverageType.LATTE))
                .setSize(Size.MEDIUM)
                .setMilk(Milk.ALMOND)
                .setSweetener(Sweetener.STEVIA)
                .setIced(true)
                .setShots(3)
                .build();
        dineIn.addItem(icedLatte);

        dineIn.printReceipt();

        // ── Order 2 : Takeout ─────────────────────────────────────────────────
        Order takeout = new Order(ServiceType.TAKEOUT);

        // Cappuccino, Small, Soy milk, 1 shot — direct builder
        Beverage cappuccino = new CappuccinoBuilder()
                .setSize(Size.SMALL)
                .setMilk(Milk.SOY)
                .setSweetener(Sweetener.SUGAR)
                .setShots(1)
                .build();
        takeout.addItem(cappuccino);

        // Hot Tea, Large, Skim milk, No sweetener
        Beverage hotTea = BeverageFactory.createBeverage(BeverageType.TEA)
                .setSize(Size.LARGE)
                .setMilk(Milk.SKIM)
                .setSweetener(Sweetener.NONE)
                .setIced(false)
                .build();
        takeout.addItem(hotTea);

        // Iced Tea, Small, No milk, Honey
        Beverage icedTea = BeverageFactory.createBeverage(BeverageType.TEA)
                .setSize(Size.SMALL)
                .setMilk(Milk.NONE)
                .setSweetener(Sweetener.HONEY)
                .setIced(true)
                .build();
        takeout.addItem(icedTea);

        takeout.printReceipt();

        // ── Order 3 : Mobile Order ────────────────────────────────────────────
        Order mobileOrder = new Order(ServiceType.MOBILE_ORDER);

        // Large Iced Latte, Whole milk, 2 shots, no sweetener
        Beverage mobileLatte = ((LatteBuilder) BeverageFactory.createBeverage(BeverageType.LATTE))
                .setSize(Size.LARGE)
                .setMilk(Milk.WHOLE)
                .setSweetener(Sweetener.NONE)
                .setIced(true)
                .setShots(2)
                .build();
        mobileOrder.addItem(mobileLatte);

        mobileOrder.printReceipt();

        System.out.println("\n=== All orders processed. ===\n");
    }
}
