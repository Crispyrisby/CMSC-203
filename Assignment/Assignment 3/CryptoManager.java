/* 
Class: CMSC203 CRN 40539 
Program: Assignment 3 
Instructor: Dr.Grinberg 
Summary of Description: This class contains static methods for performing encryption and decryption using different classical ciphers.
Due Date: 07/06/2026(<06/27/2024>) 
Integrity Pledge: I pledge that I have completed the programming assignment independently. 
I have not copied the code from a student or any source. 
Student Name: Alex Nizeyimana
*/

/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */
package BobsCircus;

/**
 * Utility class to manage Caesar, Vigenere, and Playfair encryption and
 * decryption. Designed for standard string character manipulation within
 * bounds.
 */
/**
 * A utility class that manages basic cryptographic ciphers: Caesar, Vigenere,
 * and an 8x8 variation of the Playfair cipher grid.
 */
public final class CryptoManager {

	// Boundary constants for character validation
	private static final char MIN_CHAR = ' ';
	private static final char MAX_CHAR = '_';
	private static final int TOTAL_RANGE = MAX_CHAR - MIN_CHAR + 1;
	
	// Layout configurations for the Playfair matrix
	private static final int GRID_SIZE = 8;
	private static final String GRID_ALPHABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";
	private static final char PADDING_CHAR = 'X';

	// Private constructor prevents class instantiation
	private CryptoManager() {}

	/**
	 * Validates that every character in the string falls within the allowed boundaries.
	 */
	public static boolean isStringInBounds(String inputMessage) {
		if (inputMessage == null) {
			return false;
		}

		for (int index = 0; index < inputMessage.length(); index++) {
			char currentLetter = inputMessage.charAt(index);
			if (currentLetter < MIN_CHAR || currentLetter > MAX_CHAR) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Encrypts a string by shifting characters forward by a fixed key value.
	 */
	public static String caesarEncryption(String plainText, int shiftKey) {
		if (!isStringInBounds(plainText)) {
			return "The selected string is not in bounds, Try again.";
		}

		StringBuilder result = new StringBuilder();
		// Transform negative keys or keys larger than our total range to be within limits
		int normalShift = ((shiftKey % TOTAL_RANGE) + TOTAL_RANGE) % TOTAL_RANGE;

		for (int i = 0; i < plainText.length(); i++) {
			char encryptedChar = shiftCharacter(plainText.charAt(i), normalShift);
			result.append(encryptedChar);
		}
		return result.toString();
	}

	/**
	 * Decrypts a string by shifting characters backward by a fixed key value.
	 */
	public static String caesarDecryption(String encryptedText, int shiftKey) {
		if (!isStringInBounds(encryptedText)) {
			return "The selected string is not in bounds, Try again.";
		}

		StringBuilder result = new StringBuilder();
		int normalShift = ((shiftKey % TOTAL_RANGE) + TOTAL_RANGE) % TOTAL_RANGE;
		// Subtracting shiftKey 
		int reverseShift = (TOTAL_RANGE - normalShift) % TOTAL_RANGE;

		for (int i = 0; i < encryptedText.length(); i++) {
			char decryptedChar = shiftCharacter(encryptedText.charAt(i), reverseShift);
			result.append(decryptedChar);
		}
		return result.toString();
	}

	/**
	 * Encrypts text using a repeating keyword where each letter determines a shifting amount.
	 */
	public static String vigenereEncryption(String plainText, String secretKey) {
		if (!isStringInBounds(plainText)) {
			return "The selected string is not in bounds, Try again.";
		}
		if (secretKey == null || secretKey.length() == 0) {
			return "";
		}

		StringBuilder result = new StringBuilder();
		String upperKey = secretKey.toUpperCase();

		for (int i = 0; i < plainText.length(); i++) {
			char keyChar = upperKey.charAt(i % upperKey.length());
			int explicitShift = keyChar - MIN_CHAR;
			
			char encryptedChar = shiftCharacter(plainText.charAt(i), explicitShift);
			result.append(encryptedChar);
		}
		return result.toString();
	}

	/**
	 * Decrypts text by reversing the Vigenere shifting sequence.
	 */
	public static String vigenereDecryption(String encryptedText, String secretKey) {
		if (!isStringInBounds(encryptedText)) {
			return "The selected string is not in bounds, Try again.";
		}
		if (secretKey == null || secretKey.length() == 0) {
			return "";
		}

		StringBuilder result = new StringBuilder();
		String upperKey = secretKey.toUpperCase();

		for (int i = 0; i < encryptedText.length(); i++) {
			char keyChar = upperKey.charAt(i % upperKey.length());
			int explicitShift = keyChar - MIN_CHAR;
			// Reverse shift calculation 
			int reverseShift = (TOTAL_RANGE - (explicitShift % TOTAL_RANGE)) % TOTAL_RANGE;

			char decryptedChar = shiftCharacter(encryptedText.charAt(i), reverseShift);
			result.append(decryptedChar);
		}
		return result.toString();
	}

	/**
	 * Encrypts pairs of characters using an 8x8 Playfair matrix.
	 */
	public static String playfairEncryption(String plainText, String secretKey) {
		if (!isStringInBounds(plainText)) {
			return "The selected string is not in bounds, Try again.";
		}
		if (secretKey == null || secretKey.length() == 0) {
			return "";
		}

		char[][] grid = generateGrid(secretKey);
		String formattedText = preparePlayfairText(plainText.toUpperCase());
		StringBuilder result = new StringBuilder();

		// Step through the text string 2 characters at a time
		for (int i = 0; i < formattedText.length(); i += 2) {
			char first = formattedText.charAt(i);
			char second = formattedText.charAt(i + 1);
			
			int[] loc1 = searchGrid(grid, first);
			int[] loc2 = searchGrid(grid, second);

			// Shift right for rows (+1), shift down for columns (+1)
			processGridMapping(grid, result, loc1, loc2, 1);
		}
		return result.toString();
	}

	/**
	 * Decrypts pairs of characters backwards using the 8x8 Playfair matrix.
	 */
	public static String playfairDecryption(String encryptedText, String secretKey) {
		if (!isStringInBounds(encryptedText)) {
			return "The selected string is not in bounds, Try again.";
		}
		if (encryptedText.length() % 2 != 0) {
			return "Invalid ciphertext length.";
		}

		char[][] grid = generateGrid(secretKey);
		StringBuilder rawDecrypted = new StringBuilder();

		for (int i = 0; i < encryptedText.length(); i += 2) {
			char first = encryptedText.charAt(i);
			char second = encryptedText.charAt(i + 1);
			
			int[] loc1 = searchGrid(grid, first);
			int[] loc2 = searchGrid(grid, second);

			// Shift left for rows (+7 matches -1 mod 8), shift up for columns (+7 matches -1 mod 8)
			processGridMapping(grid, rawDecrypted, loc1, loc2, 7);
		}
		return removePlayfairPadding(rawDecrypted.toString());
	}

	// Helper method to handle standard modular shift math for Caesar and Vigenere
	private static char shiftCharacter(char baseChar, int shiftValue) {
		int zeroBasedPosition = baseChar - MIN_CHAR;
		int newPosition = (zeroBasedPosition + shiftValue) % TOTAL_RANGE;
		return (char) (newPosition + MIN_CHAR);
	}

	// Helper method to split matching characters and append padding flags to odd lengths
	private static String preparePlayfairText(String text) {
		StringBuilder engine = new StringBuilder();
		int i = 0;
		while (i < text.length()) {
			char primary = text.charAt(i);
			engine.append(primary);
			
			if (i + 1 < text.length()) {
				char secondary = text.charAt(i + 1);
				if (primary == secondary) {
					engine.append(PADDING_CHAR);
					i += 1;
				} else {
					engine.append(secondary);
					i += 2;
				}
			} else {
				engine.append(PADDING_CHAR);
				i += 1;
			}
		}
		return engine.toString();
	}

	// Helper method that maps grid coordinates based on directional matrix rules
	private static void processGridMapping(char[][] grid, StringBuilder buffer, int[] loc1, int[] loc2, int shiftAmt) {
		int r1 = loc1[0], c1 = loc1[1];
		int r2 = loc2[0], c2 = loc2[1];

		if (r1 == r2) {
			buffer.append(grid[r1][(c1 + shiftAmt) % GRID_SIZE]);
			buffer.append(grid[r2][(c2 + shiftAmt) % GRID_SIZE]);
		} else if (c1 == c2) {
			buffer.append(grid[(r1 + shiftAmt) % GRID_SIZE][c1]);
			buffer.append(grid[(r2 + shiftAmt) % GRID_SIZE][c2]);
		} else {
			buffer.append(grid[r1][c2]);
			buffer.append(grid[r2][c1]);
		}
	}

	// Helper method to remove structural 'X' symbols injected during processing
	private static String removePlayfairPadding(String decryptedText) {
		StringBuilder cleanBuffer = new StringBuilder();
		for (int i = 0; i < decryptedText.length(); i++) {
			char current = decryptedText.charAt(i);
			
			// If X was placed between identical letters (e.g. L X L), skip the X
			if (current == PADDING_CHAR && i > 0 && i + 1 < decryptedText.length() 
					&& decryptedText.charAt(i - 1) == decryptedText.charAt(i + 1)) {
				continue;
			}
			cleanBuffer.append(current);
		}
		// If a trailing padding X exists at the end of the line, remove it
		if (cleanBuffer.length() > 0 && cleanBuffer.charAt(cleanBuffer.length() - 1) == PADDING_CHAR) {
			cleanBuffer.setLength(cleanBuffer.length() - 1);
		}
		return cleanBuffer.toString();
	}

	// Helper method to populate our unique key sequence layout inside the grid matrix
	private static char[][] generateGrid(String secretKey) {
		String upperKey = secretKey.toUpperCase();
		StringBuilder sequenceBuilder = new StringBuilder();

		// Add non-duplicate characters from our secret key string
		for (int i = 0; i < upperKey.length(); i++) {
			char target = upperKey.charAt(i);
			if (GRID_ALPHABET.indexOf(target) != -1) {
				if (sequenceBuilder.indexOf(String.valueOf(target)) == -1) {
					sequenceBuilder.append(target);
				}
			}
		}
		
		// Fill out remaining cells with character items from our global alphabet constant
		for (int i = 0; i < GRID_ALPHABET.length(); i++) {
			char baseLetter = GRID_ALPHABET.charAt(i);
			if (sequenceBuilder.indexOf(String.valueOf(baseLetter)) == -1) {
				sequenceBuilder.append(baseLetter);
			}
		}

		char[][] gridMatrix = new char[GRID_SIZE][GRID_SIZE];
		int directIndex = 0;
		for (int row = 0; row < GRID_SIZE; row++) {
			for (int col = 0; col < GRID_SIZE; col++) {
				gridMatrix[row][col] = sequenceBuilder.charAt(directIndex);
				directIndex++;
			}
		}
		return gridMatrix;
	}

	// Helper method tracking position coordinates of target values inside the grid layout
	private static int[] searchGrid(char[][] structuralGrid, char targetChar) {
		for (int row = 0; row < GRID_SIZE; row++) {
			for (int col = 0; col < GRID_SIZE; col++) {
				if (structuralGrid[row][col] == targetChar) {
					return new int[] { row, col };
				}
			}
		}
		return new int[] { 0, 0 }; // Baseline safe fallback
	}
}
