import javax.swing.*;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        // Declare variables
        Costumer[] costumers;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String originator;
        String beneficiary;

        // Initiate costumers
        costumers = new Costumer[]{
                new Costumer("Carlos Souza", " 123.456.789-00", 5000),
                new Costumer("Marcelo Mendes", "234.567.890-11", 4500),
                new Costumer("Alex Grossi", "345.678.901-22", 4.200),
                new Costumer("Nisflei Galvão", "456.789.012-33", 6.200),
                new Costumer("Myrna Yoshie", "567.890.123-44", 5.700)
        };

        int choice;

        // Validate choice
        do {
            do {
                choice = 0;
                System.out.println(menu());
                try {
                    choice = scanner.nextInt();
                } catch (InputMismatchException ime) {
                    System.out.println("Error: The input must be an integer. Log: " + ime);
                    scanner.nextLine(); // Clear buffer
                }
                if (choice < 1 || choice > 3) {
                    choice = 0;
                }
            } while (choice == 0);

            // Make actions according to choice
            if (choice == 1) {
                System.out.println("In development");
            } else if (choice == 2) {
                double value = random.nextDouble(-700, 7000);
                // Solve originator
                System.out.println("Type your name: ");
                scanner.nextLine(); // Clear buffer
                originator = scanner.nextLine();
                System.out.println("Type the beneficiary's name: ");
                beneficiary = scanner.nextLine();

                // Call method for transferation
                if (Transferation.transfer(value, costumers, originator, beneficiary)){
                    // Validate the originator's object
                    Costumer originatorObj = null;
                    for (int x = 0; x < costumers.length; x++){
                        if (costumers[x].getName().equals(originator)) originatorObj = costumers[x];
                    }
                    // Validate beneficiary's object
                    Costumer beneficiaryObj = null;
                    for (int x = 0; x < costumers.length; x++){
                        if (costumers[x].getName().equals(beneficiary)) beneficiaryObj = costumers[x];
                    }

                    // Messages for user
                    System.out.println("Transferência de R$" + String.format("%.2f", value) + "de " + originator + " para " + beneficiary + "\n" +
                            "realizada com sucesso!");

                    System.out.println("Saldo atual de " + originator + ": R$" + String.format("%.2f", originatorObj.getBalance()) + " "); // Do not need NullPointerException. Code block already asserts that.
                    System.out.println("Saldo atual de " + beneficiary + ": R$" + String.format("%.2f", beneficiaryObj.getBalance()) + ". "); // // Do not need NullPointerException. Code block already asserts that.
                } else {
                    System.out.println("Transferência de R$" + String.format("%.2f", value) + " para " + beneficiary + " não pôde ser realizada!");
                }
            }
        } while (choice != 3);
    }
    // Static Methods
    public static String menu(){
        return """
                    Welcome to PicPay
                ------------------------
                [1] Withdrawal
                [2] Make transferation
                [3] Leave
                Type your action: 
                """;
    }
}