/*
Class: CMSC203 CRN 40539 
Program: Assignment #5 
Instructor: Grigoriy Grinberg 
Summary of Description: This is a ragged 2D array that reads sales data from a text file. 
Write summary results to an output file and uses a set of static utility methods to compute row/column totals, highest/lowest values, and overall totals 
Due Date: 07/20/2026 
Integrity Pledge: I pledge that I have completed the programming assignment independently. 
I have not copied the code from a student or any source. 
Name: Alex Nizeyimana 
 */
import java.io.*;
import java.util.Scanner;
 
public class SalesAppDriver {
 
    /**
     * Main method. Prompts for file names, loads data, displays stats,
     * and writes a summary file.
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
 
        System.out.print("Enter input file name: ");
        String inputFile = keyboard.nextLine().trim();
 
        System.out.print("Enter output file name: ");
        String outputFile = keyboard.nextLine().trim();
 
        keyboard.close();
 
        double[][] data;
 
        // Read data from input file
        try {
            data = SalesFileIO.readSalesData(inputFile);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Input file not found: " + inputFile);
            return;
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid number found in data file.");
            return;
        }
 
        // Display computed statistics
        System.out.println("\nData loaded from " + inputFile);
        System.out.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        System.out.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));
        System.out.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
        System.out.printf("Lowest sale: %.2f%n%n", SalesDataUtility.getLowestInArray(data));
 
        for (int r = 0; r < data.length; r++) {
            System.out.printf("Row %d total: %.2f%n", r, SalesDataUtility.getRowTotal(data, r));
        }
 
        // Write summary to output file
        try {
            SalesFileIO.writeSummary(outputFile, data);
            System.out.println("\nSummary written to " + outputFile);
        } catch (IOException e) {
            System.out.println("ERROR writing summary: " + e.getMessage());
        }
    }
}