package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String FILE_PATH = "src/main/resources/transactions.csv";

    public static void saveTransaction(Transaction transaction){
    try(BufferedWriter fw = new BufferedWriter(new FileWriter(FILE_PATH, true))){
        fw.write(transaction.toCSV());
        fw.newLine();
    } catch (IOException ex) {
        System.out.println("Could not save transaction." + ex.getMessage());
    }
    }
    public static List<Transaction> readTransaction() {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader fr = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = fr.readLine())!= null){
                String[] parts = line.split("\\|");
                if(parts.length == 5){
                    Transaction t = new Transaction(parts[0],parts[1],parts[2],parts[3],Double.parseDouble(parts[4]));
                transactions.add(t);
                }
            }
        }
        catch (IOException ex){
            System.out.println("Could not read transaction" + ex.getMessage());
        }
        return transactions;
    }
}
