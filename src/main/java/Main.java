import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        String input = myScanner.nextLine();

        double firstNumber = Double.parseDouble(input);

        System.out.println("Enter the second number:");
        String secondNumber = myScanner.nextLine();

        double secondNumberDouble = Double.parseDouble(secondNumber);

        System.out.println("\nPossible calculations:");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");

        System.out.print("\nPlease select an option: ");
        String userChoice = myScanner.nextLine();

        double result = firstNumber * secondNumberDouble;
        System.out.println(firstNumber + " * " + secondNumber + " = " + result);









    }
}
