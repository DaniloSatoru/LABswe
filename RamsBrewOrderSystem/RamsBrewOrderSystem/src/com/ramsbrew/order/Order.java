package com.ramsbrew.order;

import com.ramsbrew.beverages.Beverage;
import com.ramsbrew.enums.ServiceType;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer order at Ram's Brew.
 * Holds one or more Beverage items and a ServiceType.
 */
public class Order {

    private static int nextId = 1000;

    private final int         orderId;
    private final ServiceType serviceType;
    private final List<Beverage> items = new ArrayList<>();

    public Order(ServiceType serviceType) {
        this.orderId     = nextId++;
        this.serviceType = serviceType;
    }


    public void addItem(Beverage beverage) {
        if (beverage == null) throw new IllegalArgumentException("Beverage cannot be null.");
        items.add(beverage);
    }


    public void removeItem(int index) {
        if (index < 0 || index >= items.size())
            throw new IndexOutOfBoundsException("Invalid item index: " + index);
        items.remove(index);
    }


    public double getTotal() {
        return items.stream().mapToDouble(Beverage::getPrice).sum();
    }


    public void printReceipt() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         Ram's Brew — Farmingdale State        ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf ("║  Order #%-5d        %-20s  ║%n",
                orderId, serviceType.getLabel());
        System.out.println("╠══════════════════════════════════════════════╣");

        if (items.isEmpty()) {
            System.out.println("║  (no items)                                  ║");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.printf("║  %d. %-42s║%n", i + 1, items.get(i));
            }
        }

        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf ("║  TOTAL:                              $%7.2f  ║%n", getTotal());
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public int           getOrderId()    { return orderId; }
    public ServiceType   getServiceType(){ return serviceType; }
    public List<Beverage> getItems()     { return new ArrayList<>(items); }
    public boolean       isEmpty()       { return items.isEmpty(); }
}
