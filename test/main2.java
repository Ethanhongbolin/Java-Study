/**************************
•⁠  ⁠Name:        Change One Letter Game
•⁠  ⁠Author:      Kartik Marwaha
•⁠  ⁠Date:        November 26, 2026
•⁠  ⁠Purpose:     A two-player word game where players take turns changing one 
*              letter at a time to transform a start word into a goal word.
***************************/

package test;
import java.io.File;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class main2 {
	
	static String[] dictionary;
	
	public static void main(String[] args) {
		dictionary = getFileContents("test/Dictionary.txt");
		String error = "";
		String goalWord = "";
		String currentWord = "";
		String instructions = "";
		int counter = 0;
		String winner = "";
		String newWord = "";
		char[] currentWordArray = null;
		
		// Getting start and goal word from user
		currentWord = getWordFromUser("Player 1, \nPlease enter a valid 4-letter English word to begin the game: ");
		IO.println(currentWord);
		
		do {
			goalWord = getWordFromUser(error + "Player 2, \nPlease enter a valid 4-letter English word as your goal word: ");
			error = "The goal word cannot be the same as the starting word, please try again: \n\n";
		} while(currentWord.equals(goalWord));
		
		// Repeatedly collects moves and updates the current word only when the new word is valid.
		error = "";	
		do { 
			instructions = getInstructionFromUser(error, currentWord, goalWord, counter);
			currentWordArray = currentWord.toCharArray();				  
			currentWordArray[Character.getNumericValue(instructions.charAt(0))] = instructions.charAt(2);
			newWord = new String (currentWordArray);
			
			// Check if new word is valid
			if(!isValidWord(newWord)) {
				error = "New word " + newWord + " is invalid, please change 1 letter to a valid word! \n\n";
				continue; 
			} // if
			
			//Check if new word is same as old one
			if(newWord.equals(currentWord)) {
				error = "Your new word must differ from the current word. Please try again. \n\n";
				continue;
			} // if
			 
			counter ++; 
			currentWord = newWord;
			IO.println(currentWord);
			error = "";
		} while(!currentWord.equals(goalWord));

		// Determines the winner based on the total number of valid moves.
		winner = (counter % 2 == 0)? "Player 2" : "Player 1";
		IO.println(winner + " wins in " + counter + " valid moves.");
		
	} // main method
	
	
	// Validates the user's move instructions and returns a correctly formatted instruction.
	public static String getInstructionFromUser(String error, String currentWord, String goalWord, int counter) {
		String instruction = "";
		char charAt0 = '0';
		char charAt2 = '0';
		String userInstructions = "Change exactly ONE letter to create a new valid English word. \nEnter the position "
				+ "of the letter you want to change (0-3), followed by a space, and the new letter. \nRemember "
				+ "positions start at 0, not 1.";
		String currentInfo = "Current Word: " + currentWord + "\nGoal Word: " + goalWord + "\n\n";
		String player = (counter % 2 == 0)? "Player 1,\n" : "Player 2,\n";
		
		do {
			instruction = JOptionPane.showInputDialog(error + currentInfo + player + userInstructions  );
			if(instruction == null) {
				System.exit(0);  
			} // if
			instruction = instruction.trim();
			if(instruction.length() != 3 || instruction.charAt(1) != ' ') {
				error = "Your move must contain a position number (0-3), followed by exactly one space, and then one letter.\n\n";
				continue;
			} // if
	
			instruction = instruction.toLowerCase();
			charAt0 = instruction.charAt(0);
			charAt2 = instruction.charAt(2);
			
			if(charAt0 < '0' || charAt0 > '3' ) {
				error = "Invalid position! Please enter a number from 0 to 3 to select which letter you want to change. \n\n";
				continue;
			} // if
			if(charAt2 < 'a' || charAt2 > 'z') {
				 error = "Invalid letter! You must enter a single English letter from a to z. Numbers and symbols are not allowed. \n\n";
				 continue;
			} // if
			return instruction;
		} while (true);
	} // getInstructionFromUser
	
	
	// Returns true if the word contains exactly four letters and exists in the dictionary.
	 public static boolean isValidWord(String word) {
		 word = word.toLowerCase();
		 
		// Uses the first letter to select the appropriate dictionary section
		 return (word.length() == 4 && word.matches("[a-z]+") && dictionary[word.charAt(0) - 'a'].contains(word));
	 } // isValidWord
	 
	 
	 // Takes a question and displays it while asking the user for a valid word and returns it
	 public static String getWordFromUser(String question) {
		 String word = "";
		 String error = "";
		 do {
			 word = JOptionPane.showInputDialog(error + question);
			 if(word == null) {
				 System.exit(0);
			 } // if
			 word = word.trim(); 
			 if(word.length() != 4) {
				 error = "Your word must contain exactly 4 letters, please try again! \n\n";
				 continue;
			 } // if
			 if(!word.matches("[a-zA-Z]+")) {
				 error = "Your word can only contain letters(a-z), please try again! \n\n";
				 continue;
			 } // if
			 if(!isValidWord(word)) {
				  error = "The word " + word + " is not a valid word, please try again with a valid word! \n\n";
				  continue; 
			 } // if
			 word = word.toLowerCase();
			 return word;
		 } while (true); 
	 } // getWordFromUser
	 
	 
	// Reads file into an array
	    public static String[] getFileContents(String fileName) {
	        String[] contents = null;
	        int count = 0;

	        try {
	            // first pass: count lines
	            Scanner scanner = new Scanner(new File(fileName));
	            while (scanner.hasNextLine()) {
	                scanner.nextLine();
	                count++;
	            } // while
	            scanner.close();

	            // create array
	            contents = new String[count];

	            // second pass: read lines
	            scanner = new Scanner(new File(fileName));
	            for (int i = 0; i < count; i++) {
	                contents[i] = scanner.nextLine();
	            } // for
	            scanner.close();

	        } catch (Exception e) {
	            System.out.println("File Input Error");
	        } // catch

	        return contents;
	    } // getFileContents
	    
} // class