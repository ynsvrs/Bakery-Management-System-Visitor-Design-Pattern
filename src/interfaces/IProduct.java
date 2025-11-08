package interfaces;

public interface IProduct {
    void accept(IProductVisitor visitor);
    String getName();
}
