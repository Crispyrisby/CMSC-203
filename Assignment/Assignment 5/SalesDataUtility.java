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
public class SalesDataUtility {
 
    /**
     * Returns the total of all values in the ragged 2D array.
     * @param data ragged 2D array of sales values
     * @return sum of all elements
     */
    public static double getTotal(double[][] data) {
        double total = 0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                total += data[r][c];
            }
        }
        return total;
    }
 
    /**
     * Returns the average of all values in the ragged 2D array.
     * @param data ragged 2D array of sales values
     * @return average of all elements
     */
    public static double getAverage(double[][] data) {
        int count = 0;
        for (int r = 0; r < data.length; r++) {
            count += data[r].length;
        }
        if (count == 0) return 0;
        return getTotal(data) / count;
    }
 
    /**
     * Returns the total of all values in a specified row.
     * @param data ragged 2D array of sales values
     * @param row  the row index to sum
     * @return sum of elements in the given row
     */
    public static double getRowTotal(double[][] data, int row) {
        double total = 0;
        for (int c = 0; c < data[row].length; c++) {
            total += data[row][c];
        }
        return total;
    }
 
    /**
     * Returns the total of all values in a specified column.
     * Rows that do not have that column index are skipped.
     * @param data ragged 2D array of sales values
     * @param col  the column index to sum
     * @return sum of elements in the given column
     */
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0;
        for (int r = 0; r < data.length; r++) {
            if (col < data[r].length) {
                total += data[r][col];
            }
        }
        return total;
    }
 
    /**
     * Returns the highest value in a specified row.
     * @param data ragged 2D array of sales values
     * @param row  the row index to search
     * @return highest element in the given row
     */
    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > highest) {
                highest = data[row][c];
            }
        }
        return highest;
    }
 
    /**
     * Returns the lowest value in a specified row.
     * @param data ragged 2D array of sales values
     * @param row  the row index to search
     * @return lowest element in the given row
     */
    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest) {
                lowest = data[row][c];
            }
        }
        return lowest;
    }
 
    /**
     * Returns the highest value across the entire ragged 2D array.
     * @param data ragged 2D array of sales values
     * @return highest element in the entire array
     */
    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] > highest) {
                    highest = data[r][c];
                }
            }
        }
        return highest;
    }
 
    /**
     * Returns the lowest value across the entire ragged 2D array.
     * @param data ragged 2D array of sales values
     * @return lowest element in the entire array
     */
    public static double getLowestInArray(double[][] data) {
        double lowest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] < lowest) {
                    lowest = data[r][c];
                }
            }
        }
        return lowest;
    }
}