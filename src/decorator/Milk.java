package decorator;

public class Milk extends BeverageDecorator {
    public Milk(Beverage base) { super(base); }
    public String description() { return base.description() + " + Milk"; }
    public double cost() { return base.cost() + 0.40; }
}
