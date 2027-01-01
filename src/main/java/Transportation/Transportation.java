package Transportation;

public class Transportation {

    public int speed;
    public int seats;
    public String model;
    public String compName;
    public int price;

    public void move() {
        System.out.println("Transportation moving");
    }

    public void startEngine() {
        System.out.println("Engine starting");
    }

    public void killEngine() {
        System.out.println("Engine shutting down");
    }


}