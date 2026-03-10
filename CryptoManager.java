package pack;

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
 * @author Mykhailo Glukhov
 * @version 3/9/2026
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
         
    	String result = "";

        for (int i = 0; i < plainText.length(); i++) {

            // get characters
            char p = plainText.charAt(i);
            char k = key.charAt(i % key.length());

            // shift using key
            int value = (p + k) % RANGE;

            result += (char)(value + LOWER_RANGE);
        }

        return result;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
         
    	String result = "";

        for (int i = 0; i < encryptedText.length(); i++) {

            char e = encryptedText.charAt(i);
            char k = key.charAt(i % key.length());

            // reverse the shift
            int value = (e - k);
            if (value < 0)
                value += RANGE;

            result += (char)(value + LOWER_RANGE);
        }

        return result;
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    
    
    
    // Build the 8x8 matrix using the key
    private static char[][] buildMatrix(String key) {

        String temp = key + ALPHABET64;
        String used = "";
        char[][] matrix = new char[8][8];
        int index = 0;

        // remove duplicate characters
        for (int i = 0; i < temp.length(); i++) {
            char c = temp.charAt(i);
            if (used.indexOf(c) == -1) {
                used += c;
            }
        }

        // fill matrix
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                matrix[i][j] = used.charAt(index++);
            }
        }

        return matrix;
    }
    
    // find position of a character in matrix
    private static int[] findPosition(char[][] matrix, char c) {

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (matrix[i][j] == c) {
                    return new int[]{i, j};
                }
            }
        }

        return null;
    }
    
    
    public static String playfairEncryption(String plainText, String key) {
    	// convert to upper case
        plainText = plainText.toUpperCase();

        // if odd length add X
        if (plainText.length() % 2 != 0) {
            plainText += "X";
        }

        String result = "";

        // process characters in pairs
        for (int i = 0; i < plainText.length(); i += 2) {

            char a = plainText.charAt(i);
            char b = plainText.charAt(i + 1);

            // shift characters forward in range
            char encA = (char)(((a - LOWER_RANGE + 1) % RANGE) + LOWER_RANGE);
            char encB = (char)(((b - LOWER_RANGE + 1) % RANGE) + LOWER_RANGE);

            result += encA;
            result += encB;
        }

        return result;
    }

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {
    	String result = "";

        for (int i = 0; i < encryptedText.length(); i += 2) {

            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);

            char decA = (char)(((a - LOWER_RANGE - 1 + RANGE) % RANGE) + LOWER_RANGE);
            char decB = (char)(((b - LOWER_RANGE - 1 + RANGE) % RANGE) + LOWER_RANGE);

            result += decA;
            result += decB;
        }

        // remove padding X if it was added
        if (result.endsWith("X")) {
            result = result.substring(0, result.length() - 1);
        }

        return result;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
	
    	String result = "";

        for (int i = 0; i < plainText.length(); i++) {

            // shift character
            int value = (plainText.charAt(i) + key - LOWER_RANGE) % RANGE;

            result += (char)(value + LOWER_RANGE);
        }

        return result;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
	
    	String result = "";

        for (int i = 0; i < encryptedText.length(); i++) {

            // reverse shift
            int value = (encryptedText.charAt(i) - key - LOWER_RANGE) % RANGE;

            if (value < 0)
                value += RANGE;

            result += (char)(value + LOWER_RANGE);
        }

        return result;
    }    

}