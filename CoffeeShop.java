import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

interface Coffee {
    String getDescription();
    double getCost();
}

class BlackCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Black Coffee";
    }

    @Override
    public double getCost() {
        return 100.00;
    }
}

abstract class CoffeeDecorator implements Coffee {
    private final Coffee wrappedCoffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.wrappedCoffee = coffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}

class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return super.getCost() + 25.00;
    }
}

class CaramelSyrup extends CoffeeDecorator {
    public CaramelSyrup(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Caramel Syrup";
    }

    @Override
    public double getCost() {
        return super.getCost() + 40.00;
    }
}

public class CoffeeShop {
    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8.name());

        Coffee plain = new BlackCoffee();
        printOrder(out, plain);

        Coffee withMilk = new Milk(new BlackCoffee());
        printOrder(out, withMilk);

        Coffee milkAndCaramel = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(out, milkAndCaramel);

        Coffee doubleMilk = new Milk(new Milk(new BlackCoffee()));
        printOrder(out, doubleMilk);
    }

    private static void printOrder(PrintStream out, Coffee coffee) {
        out.printf("%s = \u20B1%.2f%n", coffee.getDescription(), coffee.getCost());
    }
}
