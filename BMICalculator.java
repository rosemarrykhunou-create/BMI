import java.util.Scanner;
import java.util.Locale;

public class BMICalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        char repeat;
        do {
            int unitChoice = getUnitChoice(scanner);
            double weight = (unitChoice == 1)
                ? getValidInput(scanner, "Enter your weight in kilograms:", 10, 600)
                : getValidInput(scanner, "Enter your weight in pounds:", 22, 1300);
            double height = (unitChoice == 1)
                ? getValidInput(scanner, "Enter your height in meters:", 0.5, 2.5)
                : getValidInput(scanner, "Enter your height in inches:", 20, 100);
            double bmi = calculator(unitChoice, weight, height);
            printBMIResult(bmi);
            repeat = askToRepeat(scanner);
            System.out.println();
        } while (repeat == 'Y' || repeat == 'y');
    }

    public static int getUnitChoice(Scanner scanner) {
        int choice;
        while (true) {
            System.out.println("Select a preferred unit:\n"
                + "1. Metric (kg, m)\n"
                + "2. Imperial (lbs, in)\n"
                + "Please select either option 1 or option 2:");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice == 1 || choice == 2) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter either 1 or 2.");
                }
            } else {
                System.out.println("Invalid choice. Please enter a number (1 or 2).");
                scanner.next();
            }
        }
        return choice;
    }

    public static double getValidInput(Scanner scanner, String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.println(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                if (value >= min && value <= max) {
                    break;
                } else {
                    System.out.printf("Please enter a value between %.1f and %.1f.%n", min, max);
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return value;
    }

    public static double calculator(int unitChoice, double weight, double height) {
        double totalBMI;
        if (unitChoice == 1) {
            totalBMI = weight / (height * height);
        } else {
            totalBMI = (703 * weight) / (height * height);
        }
        return totalBMI;
    }

    public static void printBMIResult(double bmi) {
        System.out.printf("%nYour BMI is: %.2f%n", bmi);
        if (bmi < 18.5) {
            System.out.println("Category: Underweight");
            System.out.println("Comment: Get your greens up fn.");
            System.out.println("         Consider eating more balanced meals and consulting a doctor.");
        } else if (bmi < 25.0) {
            System.out.println("Category: Normal weight");
            System.out.println("Comment: You're petite. Body coffee, tea is too weak");
            System.out.println("         Keep up the balanced diet and regular activity.");
        } else if (bmi < 30.0) {
            System.out.println("Category: Overweight");
            System.out.println("Comment: yah neh");
            System.out.println("         Small lifestyle changes like daily walks can make a difference.");
        } else {
            System.out.println("Category: Obese");
            System.out.println("Comment: Put that sweet down it aint worth it.");
            System.out.println("         Get off that couch and walk to your doctor you might need it.");
        }
    }

    public static char askToRepeat(Scanner scanner) {
        System.out.print("Would you like to calculate again? (Y/N): ");
        String input = scanner.next();
        return input.charAt(0);
    }
}
