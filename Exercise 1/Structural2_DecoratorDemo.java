interface Coffee {
    String getDescription();
    int getCost();
}

class BasicCoffee implements Coffee {
    public String getDescription() {
        return "Basic Coffee";
    }
    public int getCost() {
        return 50;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;
    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }
    public int getCost() {
        return decoratedCoffee.getCost();
    }
}

class MilkCoffee extends CoffeeDecorator {
    public MilkCoffee(Coffee coffee) {
        super(coffee);
    }
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }
    public int getCost() {
        return super.getCost() + 20;
    }
}

class SugarCoffee extends CoffeeDecorator {
    public SugarCoffee(Coffee coffee) {
        super(coffee);
    }
    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }
    public int getCost() {
        return super.getCost() + 10;
    }
}

public class Structural2_DecoratorDemo {
    public static void main(String[] args) {
        Coffee coffee = new BasicCoffee();
        coffee = new MilkCoffee(coffee);
        coffee = new SugarCoffee(coffee);
        System.out.println(coffee.getDescription() + " -> " + coffee.getCost());
    }
}

// Dynamically adds features (milk, sugar) to coffee objects without modifying the base coffee class.