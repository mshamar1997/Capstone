package org.example;

import java.time.LocalDate;
import java.util.List;
//had problems here
public class Reports {
    // Month-to-Date
    public static void reportMonthToDate() {
        List<Transaction> transactions = FileManager.readTransaction();
        LocalDate today = LocalDate.now();
        int currentMonth = today.getMonthValue();
        int currentYear = today.getYear();

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            if (t.getDate().getMonthValue() == currentMonth && t.getDate().getYear() == currentYear) {
                printTransaction(t);
            }
        }
    }

    // Previous Month
    public static void reportPreviousMonth() {
        List<Transaction> transactions = FileManager.readTransaction();
        LocalDate today = LocalDate.now();
        int previousMonth = today.getMonthValue() - 1;
        int yearForPrevMonth = today.getYear();
        if (previousMonth == 0) {
            previousMonth = 12;
            yearForPrevMonth -= 1;
        }

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            if (t.getDate().getMonthValue() == previousMonth && t.getDate().getYear() == yearForPrevMonth) {
                printTransaction(t);
            }
        }
    }

    // Year-to-Date
    public static void reportYearToDate() {
        List<Transaction> transactions = FileManager.readTransaction();
        int currentYear = LocalDate.now().getYear();

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            if (t.getDate().getYear() == currentYear) {
                printTransaction(t);
            }
        }
    }

    // Previous Year
    public static void reportPreviousYear() {
        List<Transaction> transactions = FileManager.readTransaction();
        int previousYear = LocalDate.now().getYear() - 1;

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            if (t.getDate().getYear() == previousYear) {
                printTransaction(t);
            }
        }
    }

    // Search by Vendor
    public static void reportByVendor(String vendor) {
        List<Transaction> transactions = FileManager.readTransaction();

        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            if (t.getVendor().equalsIgnoreCase(vendor)) {
                printTransaction(t);
            }
        }
    }

    // Helper method to print transactions
    private static void printTransaction(Transaction t) {
        System.out.printf(
                "Date: %s | Time: %s | Vendor: %s | Description: %s | Amount: %.2f%n",
                t.getDate(),
                t.getTime(),
                t.getVendor(),
                t.getDescription(),
                t.getAmount()
        );
    }
}

