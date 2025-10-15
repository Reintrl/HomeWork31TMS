package decorator;

public class Main {
    public static void main(String[] args) {
        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Mocha(drink);
        System.out.printf("%s -> $%.2f%n", drink.description(), drink.cost());
    }
}
