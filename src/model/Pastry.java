package model;

import interfaces.IProduct;
import interfaces.IProductVisitor;

public class Pastry implements IProduct {
    private final String name;
    private final boolean hasCream;

    public Pastry(String name, boolean hasCream) {
        this.name = name;
        this.hasCream = hasCream;
    }

    public String getName() {
        return name;
    }
    public boolean hasCream() {
        return hasCream;
    }

    @Override
    public void accept(IProductVisitor visitor) {
        visitor.visit(this);
    }
}
