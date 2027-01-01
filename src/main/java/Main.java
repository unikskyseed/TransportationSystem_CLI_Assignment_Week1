import Transportation.*;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    static void showMainMenu() {
        System.out.println("What type of transportation are you taking today?");
        System.out.println("1. Boat");
        System.out.println("2. Plane");
        System.out.println("3. Train");
        System.out.println("0. Exit");

    }

    static void showSideMenu() {
        System.out.println("Would you like to choose another trip?: ");
        System.out.println("0. NO");
        System.out.println("1. YES");
    }

    static void showPlaneMenu() {
        System.out.println("Which airline are you choosing? Please write the airline name: ");
    }
    static void showTrainMenu() {
        System.out.println("Which train company are you choosing? Please write the company's name: ");
    }
    static void showBoatMenu() {
        System.out.println("Which boat company are you choosing? Please write the company's name: ");
    }


    public static void main(String[] args) {


        // Create an array with a list of class Plane
        ArrayList<Plane> lstPlanes = new ArrayList<Plane>();
        // Create an array with a list of class Boat
        ArrayList<Boat> lstBoats = new ArrayList<Boat>();
        // Create an array with a list of class Train
        ArrayList<Train> lstTrains = new ArrayList<Train>();

        // Create list of planes,boats and trains.
        Plane plane1 = new Plane("123","boeing",100,1000,4000,4);
        Plane plane2 = new Plane("321","asiana",100,1000,2000,2);
        Plane plane3 = new Plane("213","korean",100,1000,3000,4);
        lstPlanes.add(plane1);
        lstPlanes.add(plane2);
        lstPlanes.add(plane3);

        Boat boat1 = new Boat("456","hanwha",50,200,500,4);
        Boat boat2 = new Boat("546","hyosung",40,150,350,2);
        lstBoats.add(boat1);
        lstBoats.add(boat2);

        Train train1 = new Train("789","ktx",80,300,50,5);
        Train train2 = new Train("789","srt",80,280,30,3);
        lstTrains.add(train1);
        lstTrains.add(train2);



        //Main menu
        showMainMenu();

        // Get user input.
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        while (num != 0) {
            String result;

            // Boat selected //
            if(num == 1) {
                for (Boat i : lstBoats) {
                    System.out.println("- " + i.compName);
                }

                showBoatMenu();
                result = input.next();

                for (Boat i : lstBoats) {

                    if (i.compName.equals(result)) {
                        System.out.println("You chose: " + i.compName);
                        i.showTripInfo();
                        break;
                    }
                }


            }
            // Plane selected //
            else if (num == 2) {

                for (Plane i : lstPlanes) {
                    System.out.println("- " + i.compName);
                }

                showPlaneMenu();
                result = input.next();

                for (Plane i : lstPlanes) {

                    if (i.compName.equals(result)) {
                        System.out.println("You chose: " + i.compName);
                        i.showTripInfo();
                        break;
                    }
                }

            }
            // Train selected //
            else if (num == 3) {
                for (Train i : lstTrains) {
                    System.out.println("- " + i.compName);
                }

                showTrainMenu();
                result = input.next();

                for (Train i : lstTrains) {

                    if (i.compName.equals(result)) {
                        System.out.println("You chose: " + i.compName);
                        i.showTripInfo();
                        break;
                    }
                }
            }

            // Ask user for another trip
            showSideMenu();
            num = input.nextInt();

            // If user needs another trip, repeat menu.
            if (num == 1) {
                showMainMenu();
                num = input.nextInt();
            }

        }

        System.out.println("Ending session.");

    }
}
