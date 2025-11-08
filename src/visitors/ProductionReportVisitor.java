package visitors;

import interfaces.IProductVisitor;
import model.Cake;
import model.Bread;
import model.Pastry;

public class ProductionReportVisitor implements IProductVisitor {

    @Override
    public void visit(Cake cake) {
        System.out.println("Cake '" + cake.getName() + "' - Layers: " + cake.getLayers());
    }

    @Override
    public void visit(Bread bread) {
        System.out.println("Bread '" + bread.getName() + "' - Weight: " + bread.getWeight() + "kg");
    }

    @Override
    public void visit(Pastry pastry) {
        System.out.println("Pastry '" + pastry.getName() + "' - Cream: " + (pastry.hasCream() ? "Yes" : "No"));
    }
}
