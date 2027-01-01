package Transportation;

public class Boat extends Transportation{

    public int motor;

    public Boat(String model, String compName, int seats, int speed, int price,int motor) {
        this.model = model;
        this.speed = speed;
        this.seats = seats;
        this.price = price;
        this.compName = compName;
        this.motor = motor;
    }

    @Override
    public void move() {
        System.out.println("Sailing away");
    }

    @Override
    public void startEngine() {
        System.out.println("Motors running fast");
    }

    @Override
    public void killEngine() {
        System.out.println("Motors slowing down");
    }


    public void showTripInfo() {
        System.out.println();
        System.out.println("Your trip info is as follows: ");
        System.out.println("Transportation model and company name: " + model + " " + compName);
        System.out.println("This transportation has a total seats of: " + seats);
        System.out.println("The cost of this trip will be: " + price);
        System.out.println("You will be travelling at an average of " + speed + "km/h");
        System.out.println("A total of " + motor + " motors are in this boat.");
        System.out.println("Thanks for travelling with us, we hope to see you soon");
        System.out.println();

    }

}
