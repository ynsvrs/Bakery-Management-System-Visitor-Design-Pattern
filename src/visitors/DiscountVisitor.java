package visitors;

import interfaces.IProductVisitor;
import model.Cake;
import model.Bread;
import model.Pastry;

public class DiscountVisitor implements IProductVisitor {

    @Override
    public void visit(Cake cake) {
        System.out.println("Applying 10% discount to cake: " + cake.getName());
    }

    @Override
    public void visit(Bread bread) {
        System.out.println("Applying 5% discount to bread: " + bread.getName());
    }

    @Override
    public void visit(Pastry pastry) {
        System.out.println("Applying 8% discount to pastry: " + pastry.getName());
    }
}
