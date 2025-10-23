import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        int carIsInDoor = random.nextInt(1, 4);

        boolean firstDoorCar = (carIsInDoor == 1);
        boolean secondDoorCar = (carIsInDoor == 2);
        boolean thirdDoorCar = (carIsInDoor == 3);

        Door firstDoor = new Door(firstDoorCar, false);
        Door secondDoor = new Door(secondDoorCar, false);
        Door thirdDoor = new Door(thirdDoorCar, false);

        ArrayList<Door> doors = new ArrayList<>();
        doors.add(firstDoor);
        doors.add(secondDoor);
        doors.add(thirdDoor);

        System.out.println("Welcome to the game!");
        System.out.println("Choose a door (1, 2, or 3): ");
        int firstChoice = scanner.nextInt();

        System.out.println("You chose door " + firstChoice + ".");

        int doorToOpen = -1;
        for (int i = 0; i < doors.size(); i++) {
            if ((i + 1) != firstChoice && !doors.get(i).hasCar) {
                doors.get(i).isOpen = true;
                doorToOpen = i + 1;
                break;
            }
        }

        System.out.println("Monty opens door number " + doorToOpen + " ... there is a goat.");

        System.out.print("Do you want to change your choice? (y/n): ");
        String change = scanner.next();

        int finalChoice = firstChoice;

        if (change.equalsIgnoreCase("y")) {
            for (int i = 0; i < doors.size(); i++) {
                if (!doors.get(i).isOpen && (i + 1) != firstChoice) {
                    finalChoice = i + 1;
                    break;
                }
            }
            System.out.println("You are changing your choice to door " + finalChoice + ".");
        } else {
            System.out.println("You are keeping your choice: door " + firstChoice + ".");
        }

        if (doors.get(finalChoice - 1).hasCar) {
            System.out.println("There is a car! YOU WON!");
        } else {
            System.out.println("Bad news. There is a goat :(");
        }

        System.out.println("The car was behind door " + carIsInDoor + ".");
    }
}