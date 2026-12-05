package test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JOptionPane;


    public class Main {
    public static void main(String[] args) {
        String word = getWordFromUser();
        String startWord = word.split(" ")[0];
        String goalWord = word.split(" ")[1];

            char letter;
            int index = 0;
            String newWord = startWord;
            String indexAndWord = "";
            String pastWord = startWord;
            while(!newWord.equalsIgnoreCase(goalWord)) {
            pastWord = newWord.toLowerCase();
        	indexAndWord = JOptionPane.showInputDialog("Please enter a index of the word and the letter of the word you want to change, current word is " + pastWord + ": " );
        	indexAndWord = indexAndWord.trim();
        	index = Integer.parseInt(indexAndWord.substring(0, indexAndWord.indexOf(" ")));
            while(true){
                if (index < 0 || index > 3) {
                    indexAndWord = JOptionPane.showInputDialog("Invalid index. Please enter a valid index (0-3) and letter: ");
                    indexAndWord = indexAndWord.trim();
                    index = Integer.parseInt(indexAndWord.substring(0, indexAndWord.indexOf(" ")));
                } else {
                    break;
                }
            }
        	letter = indexAndWord.charAt(indexAndWord.indexOf(" ") + 1);
        	indexAndWord = indexAndWord.trim();
        	JOptionPane.showMessageDialog(null, "Index: " + index);
        	JOptionPane.showMessageDialog(null, "Letter: " + letter);
        	newWord = pastWord.substring(0, index) + letter + pastWord.substring(index + 1);

        }

        JOptionPane.showMessageDialog(null, "Congratulations! You've reached the goal word: " + goalWord);
        
    }

    public static boolean isValidWord(String word){
        if (word == null || word.trim().length() != 4) {
            return false;
        }

        try {
            File file = new File("test/Dictionary.txt");
            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNext()) {
                    if (scanner.next().equalsIgnoreCase(word.trim())) {
                    return true;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Dictionary file not found.");
        }
        return false;
    }

    public static String getWordFromUser(){
        String startWord = JOptionPane.showInputDialog("Enter a 4-letter start word: ");
        while(true){
            Boolean statement = isValidWord(startWord);
            if(statement){
                break;
            }
            startWord = JOptionPane.showInputDialog("Invalid word. Please enter a valid 4-letter word: ");
        }
        String goalWord = JOptionPane.showInputDialog("Enter a 4-letter goal word: ");

        if(goalWord.equalsIgnoreCase(startWord)){
            goalWord = JOptionPane.showInputDialog("Congratulations! You've already reached the goal word. Please enter a different 4-letter goal word: ");
        }
        
        while(true){
            Boolean statement = isValidWord(goalWord);
            if(statement){
                break;
            }
            goalWord = JOptionPane.showInputDialog("Invalid word. Please enter a valid 4-letter word: ");
            System.exit(0);
        }
        String wholeWord = startWord + " " + goalWord;
        return wholeWord;
    }

    
}




