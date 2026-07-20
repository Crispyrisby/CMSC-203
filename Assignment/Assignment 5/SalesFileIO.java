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
import java.util.*;
 
public class SalesFileIO {
 
    /**
     * Reads sales data from a text file into a ragged 2D array.
     * Each line becomes a row; space-separated tokens become columns.
     * @param filename path to the input file
     * @return ragged 2D array of sales values
     * @throws FileNotFoundException if the file does not exist
     */
    public static double[][] readSalesData(String filename) throws FileNotFoundException {
        // First pass: count non-empty lines to size the array
        List<double[]> rows = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filename));
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] tokens = line.split("\\s+");
            double[] row = new double[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i]);
            }
            rows.add(row);
        }
        scanner.close();
        return rows.toArray(new double[0][]);
    }
 
    /**
     * Writes a formatted summary of sales data to an output file.
     * Includes total, average, highest, lowest, row totals, and column totals.
     * @param filename path to the output file
     * @param data     ragged 2D array of sales values
     * @throws IOException if the file cannot be written
     */
    public static void writeSummary(String filename, double[][] data) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(filename));
 
        writer.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        writer.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));
        writer.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
        writer.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));
        writer.println();
 
        for (int r = 0; r < data.length; r++) {
            writer.printf("Row %d total: %.2f%n", r, SalesDataUtility.getRowTotal(data, r));
        }
        writer.println();
 
        // Find max columns across all rows
        int maxCols = 0;
        for (double[] row : data) {
            if (row.length > maxCols) maxCols = row.length;
        }
        for (int c = 0; c < maxCols; c++) {
            writer.printf("Column %d total: %.2f%n", c, SalesDataUtility.getColumnTotal(data, c));
        }
 
        writer.close();
    }
}