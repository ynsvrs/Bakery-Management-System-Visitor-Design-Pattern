package model;

import interfaces.IProduct;
import interfaces.IProductVisitor;

public class Cake implements IProduct {
    private final String name;
    private final double basePrice;
    private final int layers;

    public Cake(String name, double basePrice, int layers) {
        this.name = name;
        this.basePrice = basePrice;
        this.layers = layers;
    }

    public String getName() {
        return name;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public int getLayers() {
        return layers;
    }

    @Override
    public void accept(IProductVisitor visitor) {
        visitor.visit(this);
    }
}
