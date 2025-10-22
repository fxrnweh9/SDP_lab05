// Facade

public class CoffeeMachineFacade {

    private Grinder grinder;
    private Heater heater;
    private Brewer brewer;
    private CupDispenser cupDispenser;

    public CoffeeMachineFacade(Grinder g, Heater h, Brewer b, CupDispenser c) {
        this.grinder = g;
        this.heater = h;
        this.brewer = b;
        this.cupDispenser = c;
    }

    public void makeCoffee() {
        System.out.println("Starting coffee making process...");
        grinder.on();
        grinder.grindBeans();
        heater.on();
        heater.heatWater();
        cupDispenser.on();
        cupDispenser.dispenseCup();
        brewer.on();
        brewer.brewCoffee();
        System.out.println("Coffee is ready! ☕");
    }
}
