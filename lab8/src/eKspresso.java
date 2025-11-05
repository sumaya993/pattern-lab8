interface IBeverage {
    double getCost();
    String getDescription();
}

class Coffee implements IBeverage {
    public double getCost() {
        return 50.0;
    }
    public String getDescription() {
        return "Кофе";
    }
}

abstract class BeverageDecorator implements IBeverage {
    protected IBeverage napitok;
    public BeverageDecorator(IBeverage n) {
        this.napitok = n;
    }
    public double getCost() {
        return napitok.getCost();
    }
    public String getDescription() {
        return napitok.getDescription();
    }
}

class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(IBeverage n) {
        super(n);
    }
    public double getCost() {
        return super.getCost() + 10.0;
    }
    public String getDescription() {
        return super.getDescription() + ", молоко";
    }
}

class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(IBeverage n) {
        super(n);
    }
    public double getCost() {
        return super.getCost() + 5.0;
    }
    public String getDescription() {
        return super.getDescription() + ", сахар";
    }
}

class ChocolateDecorator extends BeverageDecorator {
    public ChocolateDecorator(IBeverage n) {
        super(n);
    }
    public double getCost() {
        return super.getCost() + 15.0;
    }
    public String getDescription() {
        return super.getDescription() + ", шоколад";
    }
}

class VanillaDecorator extends BeverageDecorator {
    public VanillaDecorator(IBeverage n) {
        super(n);
    }
    public double getCost() {
        return super.getCost() + 8.0;
    }
    public String getDescription() {
        return super.getDescription() + ", ваниль";
    }
}

class CinnamonDecorator extends BeverageDecorator {
    public CinnamonDecorator(IBeverage n) {
        super(n);
    }
    public double getCost() {
        return super.getCost() + 7.0;
    }
    public String getDescription() {
        return super.getDescription() + ", корица";
    }
}

public class eKspresso {
    public static void main(String[] args) {
        IBeverage d = new Coffee();
        System.out.println("Дильназ заказала: " + d.getDescription() + " — " + d.getCost() + "₸");

        d = new MilkDecorator(d);
        System.out.println("Сумая добавила: " + d.getDescription() + " — " + d.getCost() + "₸");

        d = new SugarDecorator(d);
        System.out.println("Жеңіс выбрал: " + d.getDescription() + " — " + d.getCost() + "₸");

        d = new ChocolateDecorator(d);
        System.out.println("Мадияр решил добавить: " + d.getDescription() + " — " + d.getCost() + "₸");

        IBeverage combo = new CinnamonDecorator(new VanillaDecorator(new MilkDecorator(new Coffee())));
        System.out.println("Дильназ сегодня хочет: " + combo.getDescription() + " — " + combo.getCost() + "₸");
    }
}