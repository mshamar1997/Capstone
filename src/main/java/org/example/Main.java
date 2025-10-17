package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

//Most menus are the same
        while (running) {
            System.out.println("\n=== Welcome ===");
            System.out.println("D) Add Deposit");
            System.out.println("P) Make Payment (Debit Only)");
            System.out.println("L) Ledger");
            System.out.println("R) Reports");
            System.out.println("X) Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim().toUpperCase();
//all are just pulling the methods
            switch (choice) {
                case "D":
                    addDeposit(sc);
                    break;
                case "P":
                    makePayment(sc);
                    break;
                case "L":
                    ledgerMenu(sc);
                    break;
                case "R":
                    reportsMenu(sc);
                    break;
                case "X":
                    System.out.println("Exiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close(); // Close at the very end
    }

    // deposit methos
    private static void addDeposit(Scanner scanner) {
        System.out.println("\n=== Add Deposit ===");

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Vendor: ");
        String vendor = scanner.nextLine();

        double amount = readDouble(scanner, "Enter Amount: ");

        Transaction t = new Transaction(
                java.time.LocalDate.now(),
                java.time.LocalTime.now(),
                description,
                vendor,
                Math.abs(amount) // Deposit is always positive
        );

        FileManager.saveTransaction(t);
        System.out.println("✅ Deposit saved successfully!");
    }

    // Payment method same thing just change the math.abs
    private static void makePayment(Scanner scanner) {
        System.out.println("\n=== Make Payment ===");

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Vendor: ");
        String vendor = scanner.nextLine();

        double amount = readDouble(scanner, "Enter Amount: ");

        Transaction t = new Transaction(
                java.time.LocalDate.now(),
                java.time.LocalTime.now(),
                description,
                vendor,
                -Math.abs(amount) // Payment is negative
        );

        FileManager.saveTransaction(t);
        System.out.println("✅ Payment saved successfully!");
    }

    // --- Ledger Menu ---
    private static void ledgerMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== LEDGER MENU ===");
            System.out.println("A) View All Transactions");
            System.out.println("D) View Deposits");
            System.out.println("P) View Payments");
            System.out.println("H) Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "A":
                    Ledger.displayAll();
                    break;
                case "D":
                    Ledger.displayDeposits();
                    break;
                case "P":
                    Ledger.displayPayments();
                    break;
                case "H":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // --- Reports Menu ---
    private static void reportsMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== REPORTS MENU ===");
            System.out.println("1) Month To Date");
            System.out.println("2) Previous Month");
            System.out.println("3) Year To Date");
            System.out.println("4) Previous Year");
            System.out.println("5) Search by Vendor");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    Reports.reportMonthToDate();
                    break;
                case "2":
                    Reports.reportPreviousMonth();
                    break;
                case "3":
                    Reports.reportYearToDate();
                    break;
                case "4":
                    Reports.reportPreviousYear();
                    break;
                case "5":
                    System.out.print("Enter vendor name: ");
                    String vendor = scanner.nextLine();
                    Reports.reportByVendor(vendor);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // --- Helper method for reading doubles safely ---
    private static double readDouble(Scanner scanner, String prompt) {
        double value = 0;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Double.parseDouble(input);
                break; // valid number, exit loop
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid amount.");
            }
        }
        return value;
    }
}