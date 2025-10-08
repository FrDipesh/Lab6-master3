import java.util.Scanner;

public class Task3 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        double rectangleSide1 = 0;
        double rectangleSide2 = 0;
        double area;
        boolean validSide1 = false;
        boolean validSide2 = false;
        boolean done = false;

        do {
            System.out.println("Enter Length Side 1: ");
            if (scan.hasNextDouble()) {
                rectangleSide1 = scan.nextDouble();
                if (rectangleSide1 >= 0) {
                    validSide1 = true;
                }
                System.out.println("You have entered an invalid number. Please Try Again.");
            }
            else {
                System.out.println("You entered an invalid input. Try again.");
                scan.nextLine();
            }
        } while (!validSide1);

        do {
            System.out.println("Enter Length Side 2: ");
            if (scan.hasNextDouble()) {
                rectangleSide2 = scan.nextDouble();
                if (rectangleSide2 >= 0) {
                    validSide2 = true;
                }
                System.out.println("You have entered an invalid number. Please Try Again.");
            }
            else {
                System.out.println("You entered an invalid input. Try again.");
                scan.nextLine();
            }
        } while (!validSide2);

        area = (2 * rectangleSide1 + 2 * rectangleSide2);

        System.out.println("Your side Length 1 is: " + area + ".");

    }
}
