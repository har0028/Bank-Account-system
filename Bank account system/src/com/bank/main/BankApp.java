package com.bank.main;

import java.util.Scanner;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.service.BankService;
import com.bank.service.BankServiceImpl;

public class BankApp {

    public static void main(String[] args) {

        BankService bankService = new BankServiceImpl();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. View Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        int saNo = scanner.nextInt();
                        System.out.print("Enter Name: ");
                        String saName = scanner.next();
                        System.out.print("Enter Initial Balance: ");
                        double saBal = scanner.nextDouble();

                        bankService.createSavingsAccount(saNo, saName, saBal);
                        System.out.println("Savings Account created successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        int caNo = scanner.nextInt();
                        System.out.print("Enter Name: ");
                        String caName = scanner.next();
                        System.out.print("Enter Initial Balance: ");
                        double caBal = scanner.nextDouble();

                        bankService.createCurrentAccount(caNo, caName, caBal);
                        System.out.println("Current Account created successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        int dAcc = scanner.nextInt();
                        System.out.print("Enter Amount: ");
                        double dAmt = scanner.nextDouble();

                        bankService.deposit(dAcc, dAmt);
                        System.out.println("Deposit successful!");
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        int wAcc = scanner.nextInt();
                        System.out.print("Enter Amount: ");
                        double wAmt = scanner.nextDouble();

                        bankService.withdraw(wAcc, wAmt);
                        System.out.println("Withdrawal successful!");
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        int bAcc = scanner.nextInt();

                        System.out.println("Balance: " + bankService.checkBalance(bAcc));
                        break;

                    case 6:
                        System.out.print("Enter Account Number: ");
                        int tAcc = scanner.nextInt();

                        bankService.showTransactionHistory(tAcc);
                        break;

                    case 7:
                        System.out.println("Thank you for using Bank Application!");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (AccountNotFoundException | InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
