package org.example;


public class Book extends Item {
    private String author;

    public Book() {
        super();
    }

    public Book(String id, String name, double price, int quantity, String author) {
        super(id, name, price, quantity);
        this.author = author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return this.author;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", String.format(", author='%s'}", author));
    }
}
