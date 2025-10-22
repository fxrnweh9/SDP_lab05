// The Client

public class Main {
    public static void main(String[] args) {
        Grinder grinder = new Grinder();
        Heater heater = new Heater();
        Brewer brewer = new Brewer();
        CupDispenser cupDispenser = new CupDispenser();

        CoffeeMachineFacade coffeeMachine = new CoffeeMachineFacade(grinder, heater, brewer, cupDispenser);
        coffeeMachine.makeCoffee();
    }
}