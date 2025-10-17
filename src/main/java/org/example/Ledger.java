package org.example;

import java.util.List;

public class Ledger {

    public static void displayAll(){
        List<Transaction> transactions = FileManager.readTransaction();
//loops back through the list to show all transactions
//there are easier ways to do this
        for(int i = transactions.size() - 1; i >= 0; i--){
            Transaction t = transactions.get(i);
            printTransaction(t);
        }
    }
    public static void displayPayments(){
        List<Transaction> transactions = FileManager.readTransaction();
        for(int i = transactions.size() - 1; i >= 0; i--){
            Transaction t = transactions.get(i);
            if(t.getAmount() < 0){
                printTransaction(t);
            }
        }
    }
    public static void displayDeposits(){
        List<Transaction> transactions = FileManager.readTransaction();
        for(int i = transactions.size() - 1; i >= 0; i--){
            Transaction t = transactions.get(i);
            if(t.getAmount() > 0){
                printTransaction(t);
            }
        }
    }
    private static void printTransaction(Transaction t){
        System.out.println(   "Date: " + t.getDate() +
                " | Time: " + t.getTime() +
                " | Vendor: " + t.getVendor() +
                " | Description: " + t.getDescription() +
                " | Amount: " + t.getAmount());
    }
    }
