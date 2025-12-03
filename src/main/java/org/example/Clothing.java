package org.example;

public class Clothing extends Item{

    private String size;

    public Clothing()
    {
        super();
    }

    public Clothing(String id, String name, double price, int quantity , String size)
    {
        super(id,name,price,quantity);
        this.size = size;
    }

    public void setSize(String size)
    {
        this.size = size;
    }

    public String getSize()
    {
        return this.size;
    }
    @Override
    public String toString() {
        return super.toString().replace("}", String.format(", size='%s'}", size));
    }
}
