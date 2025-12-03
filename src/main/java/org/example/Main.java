package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Item> items = new ArrayList<>();

        // Electronics
        items.add(new Electronics("E100", "Smartphone", 699.99, 10, 24));
        items.add(new Electronics("E200", "Headphones", 59.99, 50, 12));

        // Clothing
        items.add(new Clothing("C100", "T-Shirt", 19.99, 200, "M"));
        items.add(new Clothing("C200", "Jacket", 99.99, 30, "L"));

        // Books
        items.add(new Book("B100", "Algorithms", 39.50, 40, "S. Dasgupta"));
        items.add(new Book("B200", "Clean Code", 42.00, 15, "R. C. Martin"));

        System.out.println("Original list:");
        items.forEach(System.out::println);

        // Sort by name using Comparable<Item> (compareTo)
        Collections.sort(items);
        System.out.println("\nSorted by name (using compareTo):");
        items.forEach(System.out::println);

        // Sort by price using Comparator
        items.sort(Comparator.comparingDouble(Item::getPrice));
        System.out.println("\nSorted by price (ascending):");
        items.forEach(System.out::println);

        // If you want descending price:
        items.sort(Comparator.comparingDouble(Item::getPrice).reversed());
        System.out.println("\nSorted by price (descending):");
        items.forEach(System.out::println);
    }
}
