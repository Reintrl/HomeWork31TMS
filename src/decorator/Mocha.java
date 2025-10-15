package decorator;

public class Mocha extends BeverageDecorator {
    public Mocha(Beverage base) { super(base); }
    public String description() { return base.description() + " + Mocha"; }
    public double cost() { return base.cost() + 0.50; }
}
