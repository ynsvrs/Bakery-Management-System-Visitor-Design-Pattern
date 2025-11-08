package model;

import interfaces.IProduct;
import interfaces.IProductVisitor;

public class Bread implements IProduct {
    private final String name;
    private final double weight;

    public Bread(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }
    public double getWeight() {
        return weight;
    }

    @Override
    public void accept(IProductVisitor visitor) {
        visitor.visit(this);
    }
}
