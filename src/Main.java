import interfaces.IProduct;
import interfaces.IProductVisitor;
import model.*;
import visitors.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IProduct> products = new ArrayList<>(); // flexible
        products.add(new Cake("Chocolate Cake", 10.0, 3));
        products.add(new Bread("Baguette", 1.2));
        products.add(new Pastry("Croissant", false));


        IProductVisitor priceCalculator = new PriceCalculationVisitor();
        IProductVisitor discountApplier = new DiscountVisitor();
        IProductVisitor reportGenerator = new ProductionReportVisitor();

        System.out.println("Prices:");
        for (IProduct p : products) {
            p.accept(priceCalculator);
        }

        System.out.println("\nDiscounts:");
        for (IProduct p : products) {
            p.accept(discountApplier);
        }

        System.out.println("\nProduction Report:");
        for (IProduct p : products) {
            p.accept(reportGenerator);
        }
    }
}
