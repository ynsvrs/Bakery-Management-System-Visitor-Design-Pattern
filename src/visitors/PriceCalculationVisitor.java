package visitors;

import interfaces.IProductVisitor;
import model.Cake;
import model.Bread;
import model.Pastry;

public class PriceCalculationVisitor implements IProductVisitor {

    @Override
    public void visit(Cake cake) {
        double price = cake.getBasePrice() + (cake.getLayers() * 2.0);
        System.out.println("Cake '" + cake.getName() + "' costs $" + price);
    }

    @Override
    public void visit(Bread bread) {
        double price = bread.getWeight() * 1.5;
        System.out.println("Bread '" + bread.getName() + "' costs $" + price);
    }

    @Override
    public void visit(Pastry pastry) {
        double price = pastry.hasCream() ? 5.0 : 3.0;
        System.out.println("Pastry '" + pastry.getName() + "' costs $" + price);
    }
}

