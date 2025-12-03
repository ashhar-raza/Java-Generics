package org.example;

public class Item implements Comparable<Item>{

    private String id;
    private String name;
    private double price;
    private int quantity;

    public Item() {
        this.id = null;
        this.name = null;
        this.price = 0.0;
        this.quantity = 0;
    }

    public Item(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Setters & Getters in standard Java style (camelCase)
    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return this.quantity;
    }

    @Override
    public int compareTo(Item o) {
        if(this.name == null && o.name == null)
            return 0;
        else if(this.name == null)
            return -1;
        else if(o.name == null)
            return 1;
        else
            return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public String toString() {
        return String.format("%s{name='%s', price=%.2f, qty=%d}", getClass().getSimpleName(), name, price, quantity);
    }
}
