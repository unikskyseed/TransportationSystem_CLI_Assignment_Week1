package Transportation;

public class Plane extends Transportation{

    int jetEngine;

    public Plane(String model, String compName, int seats, int speed, int price,int jetEngine) {
        this.model = model;
        this.speed = speed;
        this.seats = seats;
        this.price = price;
        this.compName = compName;
        this.jetEngine = jetEngine;
    }


    @Override
    public void move() {
        System.out.println("Flying high");
    }

    @Override
    public void startEngine() {
        System.out.println("Jets starting");
    }

    @Override
    public void killEngine() {
        System.out.println("Jets shutting down");
    }


    public void showTripInfo() {
        System.out.println();
        System.out.println("Your trip info is as follows: ");
        System.out.println("Transportation model and company name: " + model + " " + compName);
        System.out.println("This transportation has a total seats of: " + seats);
        System.out.println("The cost of this trip will be: " + price);
        System.out.println("You will be travelling at an average of " + speed + "km/h");
        System.out.println("A total of " + jetEngine + " jets are in this plane.");
        System.out.println("Thanks for travelling with us, we hope to see you soon");
        System.out.println();

    }
}
