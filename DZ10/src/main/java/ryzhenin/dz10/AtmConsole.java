package ryzhenin.dz10;

import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class AtmConsole {
    private final AtmService atmService;
    private final Scanner scanner;

    public AtmConsole(AtmService atmService, Scanner scanner) {
        this.atmService = atmService;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("ATM is Running");
        System.out.print("add count number: ");
        String card = scanner.nextLine();

        while (true) {
            System.out.println("\n1. Check balance");
            System.out.println("2. Withdraw money");
            System.out.println("3. add money to count");
            System.out.println("4. Exit");
            System.out.print("Choose operation: ");
            
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Enter num!");
                continue;
            }
            
            int choice = scanner.nextInt();
            
            if (choice == 1) {
                System.out.println("Your balance: " + atmService.checkBalance(card));
            } 
            else if (choice == 2) {
                System.out.print("How much do you wanna withdraw? ");
                if (scanner.hasNextDouble()) {
                    double amount = scanner.nextDouble();
                    if (atmService.withdrawMoney(card, amount)) {
                        System.out.println("Succes! Your balance is: " + atmService.checkBalance(card));
                    } else {
                        System.out.println("not enough money.");
                    }
                } else {
                    scanner.next();
                    System.out.println("Uncorrect sum.");
                }
            } 
            else if (choice == 3) {
                System.out.print("What sum do you wanna add? ");
                if (scanner.hasNextDouble()) {
                    double amount = scanner.nextDouble();
                    if (amount > 0) {
                        atmService.depositMoney(card, amount);
                        System.out.println("Succes! Your balance is: " + atmService.checkBalance(card));
                    } else {
                        System.out.println("Summ must be more than 0.");
                    }
                } else {
                    scanner.next();
                    System.out.println("Uncorrect summ.");
                }
            } 
            else if (choice == 4) {
                System.out.println(" GoodBye! ");
                break;
            } 
            else {
                System.out.println("Uncorrect.Try again.");
            }
        }
    }
}