package Transportation;

public class Train extends Transportation {


    public int wagons;


    public Train(String model, String compName, int seats, int speed, int price,int wagons) {
        this.model = model;
        this.speed = speed;
        this.seats = seats;
        this.price = price;
        this.compName = compName;
        this.wagons = wagons;
    }

    @Override
    public void move() {
        System.out.println("Rolling fast");
    }

    @Override
    public void startEngine() {
        System.out.println("Engines are running");
    }

    @Override
    public void killEngine() {
        System.out.println("Engines are shutting down");
    }


    public void showTripInfo() {
        System.out.println();
        System.out.println("Your trip info is as follows: ");
        System.out.println("Transportation model and company name: " + model + " " + compName);
        System.out.println("This transportation has a total seats of: " + seats);
        System.out.println("The cost of this trip will be: " + price);
        System.out.println("You will be travelling at an average of " + speed + "km/h");
        System.out.println("A total of " + wagons + " wagons are in this train.");
        System.out.println("Thanks for travelling with us, we hope to see you soon");
        System.out.println();

    }

}
