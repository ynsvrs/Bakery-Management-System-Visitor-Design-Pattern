package interfaces;

import model.Cake;
import model.Bread;
import model.Pastry;

public interface IProductVisitor {
    void visit(Cake cake);
    void visit(Bread bread);
    void visit(Pastry pastry);
}
