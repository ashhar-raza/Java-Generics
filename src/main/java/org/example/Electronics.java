package org.example;

public class Electronics extends Item{

    private int warranty;

    public Electronics()
    {
        super();
    }
    public Electronics(String id, String name, double price, int quantity , int warranty)
    {
        super(id,name,price,quantity);
        this.warranty = warranty;
    }

    public void setWarranty(int warranty)
    {
        this.warranty = warranty;
    }
    public int getWarranty()
    {
        return this.warranty;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", String.format(", warranty=%d}", warranty));
    }
}
