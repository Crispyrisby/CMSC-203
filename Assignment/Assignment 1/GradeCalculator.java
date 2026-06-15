/*
Class: CMSC203 CRN 40539 
Program: Assignment 1 
Instructor: Dr. Grinberg 
Summary of Description: This is a code that reads different courses in grading configuration and student scores, 
while also validating all inputs, and computes a final numeric average and letter of grade and writes a summary report to a file.
Due Date: 06/08/2026  
Integrity Pledge: I pledge that I have completed the programming assignment independently. 
I have not copied the code from a student or any source. 
Student Name: Alex Nizeyimana 
*/

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) throws IOException {

		//This is the menu for the load configuration
		String configFile = "gradeconfig.txt";
		String inputFile = "grades_input.txt";
		String outputFile = "grades_report.txt";

		System.out.println("Loading configuration from " + configFile + " ...");

		File config = new File(configFile);
		Scanner configScan = null;

		String courseName = "";
		int numCategories = 0;

		// Project Category(cat1) 
		String cat1Name = "";
		double cat1Weight = 0;

		// Quizzes Category(cat2)
		String cat2Name = "";
		double cat2Weight = 0;

		// Exams Category(cat3)
		String cat3Name = "";
		double cat3Weight = 0;

		boolean configError = false;

		try {
			configScan = new Scanner(config);

			courseName = configScan.nextLine().trim();
			numCategories = Integer.parseInt(configScan.nextLine().trim());

			double totalWeight = 0;

			if (numCategories >= 1) {
				cat1Name = configScan.nextLine().trim();
				cat1Weight = Double.parseDouble(configScan.nextLine().trim());
				totalWeight += cat1Weight;
			}
			if (numCategories >= 2) {
				cat2Name = configScan.nextLine().trim();
				cat2Weight = Double.parseDouble(configScan.nextLine().trim());
				totalWeight += cat2Weight;
			}
			if (numCategories >= 3) {
				cat3Name = configScan.nextLine().trim();
				cat3Weight = Double.parseDouble(configScan.nextLine().trim());
				totalWeight += cat3Weight;
			}

			if (totalWeight != 100) {
				System.out.println("Configuration weight error. Using default configuration.");
				configError = true;
			}

		} catch (Exception e) {
			System.out.println("Error reading configuration. Using default configuration.");
			configError = true;
		}

		//Error message in case the config cannot be read
		if (configError) {
			courseName = "CMSC203 Computer Science I";
			numCategories = 3;

			cat1Name = "Projects";
			cat1Weight = 40;

			cat2Name = "Quizzes";
			cat2Weight = 30;

			cat3Name = "Exams";
			cat3Weight = 30;
		}

		System.out.println("Configuration loaded successfully.\n");

		// Getting the students info
		System.out.println("Using input file: " + inputFile);
		System.out.println("Using output file: " + outputFile + "\n");

		Scanner inputScan = new Scanner(new File(inputFile));

		System.out.println("Reading student scores...\n");

		String firstName = inputScan.next();
		String lastName = inputScan.next();

		System.out.println("Student: " + firstName + " " + lastName);
		System.out.println("Course: " + courseName + "\n");

		//turning the categories into float to get the averages
		double cat1Avg = 0;
		double cat2Avg = 0;
		double cat3Avg = 0;

		//Projects
		String fileCategories = inputScan.next();

		if (!fileCategories.equalsIgnoreCase(cat1Name)) {
			System.out.println("Error: Category mismatch: " + fileCategories);
		}

		int numScores = inputScan.nextInt();
		while (numScores <= 0) {
			System.out.println("Invalid number of scores. Must be > 0.");
			numScores = inputScan.nextInt();
		}

		double total = 0;
		for (int i = 0; i < numScores; i++) {
			double score = inputScan.nextDouble();
			while (score < 0 || score > 100) {
				System.out.println("Invalid score. Must be 0–100.");
				score = inputScan.nextDouble();
			}
			total += score;
		}
		cat1Avg = total / numScores;

		System.out.printf("  %s (%.0f%%): average = %.2f%n", cat1Name, cat1Weight, cat1Avg);

		//Quizzes
		fileCategories = inputScan.next();

		if (!fileCategories.equalsIgnoreCase(cat2Name)) {
			System.out.println("Error: Category mismatch: " + fileCategories);
		}

		numScores = inputScan.nextInt();
		while (numScores <= 0) {
			System.out.println("Invalid number of scores. Must be > 0.");
			numScores = inputScan.nextInt();
		}

		total = 0;
		for (int i = 0; i < numScores; i++) {
			double score = inputScan.nextDouble();
			while (score < 0 || score > 100) {
				System.out.println("Invalid score. Must be 0–100.");
				score = inputScan.nextDouble();
			}
			total += score;
		}
		cat2Avg = total / numScores;

		System.out.printf("  %s (%.0f%%): average = %.2f%n", cat2Name, cat2Weight, cat2Avg);

		//Exams
		fileCategories = inputScan.next();

		if (!fileCategories.equalsIgnoreCase(cat3Name)) {
			System.out.println("Error: Category mismatch: " + fileCategories);
		}

		numScores = inputScan.nextInt();
		while (numScores <= 0) {
			System.out.println("Invalid number of scores. Must be > 0.");
			numScores = inputScan.nextInt();
		}

		total = 0;
		for (int i = 0; i < numScores; i++) {
			double score = inputScan.nextDouble();
			while (score < 0 || score > 100) {
				System.out.println("Invalid score. Must be 0–100.");
				score = inputScan.nextDouble();
			}
			total += score;
		}
		cat3Avg = total / numScores;

		System.out.printf("  %s (%.0f%%): average = %.2f%n", cat3Name, cat3Weight, cat3Avg);

		//Calculation of the final grade
		double finalGrade = cat1Avg * (cat1Weight / 100.0) + cat2Avg * (cat2Weight / 100.0)
				+ cat3Avg * (cat3Weight / 100.0);

		//Converting the number grade into a letter grade
		String letter = "";

		if (finalGrade >= 90)
			letter = "A";
		else if (finalGrade >= 80)
			letter = "B";
		else if (finalGrade >= 70)
			letter = "C";
		else if (finalGrade >= 60)
			letter = "D";
		else
			letter = "F";

		//this makes it so that if the professor wants to add a + or - to the grade
		Scanner kb = new Scanner(System.in);
		System.out.print("\nApply +/- grading? (Y/N): ");
		String choice = kb.nextLine().trim().toLowerCase();

		String finalLetter = letter;

		if (choice.equals("y")) {
			double decimal = finalGrade % 10;

			if (!letter.equals("F")) {
				if (decimal >= 7)
					finalLetter = letter + "+";
				else if (decimal < 3)
					finalLetter = letter + "-";
			}
		}
		inputScan.close();
		configScan.close();
		kb.close();

		//Output of the results
		System.out.printf("\nOverall numeric average: %.2f%n", finalGrade);
		System.out.println("Base letter grade: " + letter);
		System.out.println("Final letter grade: " + finalLetter + "\n");

		PrintWriter out = new PrintWriter(outputFile);

		out.println("Course: " + courseName);
		out.println("Student: " + firstName + " " + lastName);
		out.println();

		out.printf("%s (%.0f%%): %.2f%n", cat1Name, cat1Weight, cat1Avg);
		out.printf("%s (%.0f%%): %.2f%n", cat2Name, cat2Weight, cat2Avg);
		out.printf("%s (%.0f%%): %.2f%n", cat3Name, cat3Weight, cat3Avg);

		out.printf("%nFinal Numeric Grade: %.2f%n", finalGrade);
		out.println("Final Letter Grade: " + finalLetter);

		out.close();

		System.out.println("Summary written to " + outputFile);
		System.out.println("Program complete. Goodbye!");
	}

}
