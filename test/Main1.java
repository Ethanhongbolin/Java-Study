/*
Program Name: Change One Letter Game
Author: Ethan
Date: Nov 30, 2026
Purpose: Two-player word ladder puzzle
*/

package test;
import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.io.FileNotFoundException;

/*
What main does:
1. Main reads Dictionary.txt file and adds it into the set or collection called myDictionary.
2. Main method calls getWordFromUser to get start word and goal word.
3. Then calls the method alternateTurns to continue and play the word ladder puzzle.
*/
public class Main1 {
    public static void main(String[] args){
        HashSet<String> myDictionary = new HashSet<String>();
        File file = null;
        Scanner readDictionary = null;
        String combinedStartWordAndGoalWord = "";
        String startWord = "";
        String goalWord = "";

        /*
        Reads the file Dictionary.txt and adds it into the set called myDictionary.
        To make it easier to access and better for efficiency so you won't have to loop again every time.
        */
        try{

            //Creating a file object and then puts it into readDictionary to be prepared to be read.
            file = new File("test/Dictionary.txt");
            readDictionary = new Scanner(file);

            //It reads every word in the file Dictionary.txt, and then adds it to myDictionary.
            while(readDictionary.hasNext()){
                myDictionary.add(readDictionary.next().toLowerCase());;
            }//End while

            //Shut down scanner so it releases the file back to the operating system.
            readDictionary.close();
        }catch (FileNotFoundException e){

            //When the program can't find the file and to stop the program from crashing, it safely prints this line, and exits the program.
            JOptionPane.showMessageDialog(null, "Dictionary Not Found");
            System.exit(0);
        } //End try-catch

        /*
        Calls getWordFromUser and putting myDictionary in the parameters, so it can check if it's a valid word in the method.
        It receives a string that is a combination of the start word, followed by a space, and a goal word from the return.
         */
        combinedStartWordAndGoalWord = getWordFromUser(myDictionary);
        startWord = combinedStartWordAndGoalWord.substring(0,4);
        IO.println("Startword: " + startWord);
        goalWord = combinedStartWordAndGoalWord.substring(5);

        //Checks whether start word is already equal to goal word. Case does not apply. 
        if(startWord.equalsIgnoreCase(goalWord)){
            JOptionPane.showMessageDialog(null, "You already got it, no winners, good game.");
            System.exit(0);
        }//End if

        //Officially starts the word ladder game
        alternateTurns(startWord, goalWord, myDictionary);
    }//End main

    /*
    What getWordFromUser does:
    1. Get the start word from user
    2. Checks whether the start word is valid by calling isValidWord method, and loops if not
    3. Get Goal word from user
    4. Checks whether the goal word is valid by calling isValidWord method, and loops if not
    5. Returns a string word combined of start word and goal word with a space in between.
     */
    public static String getWordFromUser(HashSet myDictionary){
        String errorMessage1 = "INVALID, please enter a valid word";
        String goalWord = "";
        String startWord = "";
        String noCaseStartWord = "";
        /*
        What errorOrNot does:
        If errorOrNot = 0, it means that the last input was successful and valid.
        If errorOrNot = 1 or anything else than 0, it means that the last input was not valid.
        */
        int errorOrNot = 0;


        //Get start word
        noCaseStartWord = JOptionPane.showInputDialog("Enter your 4 letter startWord");

        //If user presses cancel
        if (noCaseStartWord == null){
            IO.println("System Quit");
            System.exit(0);
        }//End if

        //Makes start word lower cased then puts it in the real start word
        startWord = noCaseStartWord.toLowerCase();
        
        /*
        This while loop is just here to keep looping till it breaks.
        It breaks when the user has inputted a valid start and goal word.
        */
        while(true){
            
            /*
            What this if statement does:
            It checks if the startWord is a valid word by calling isValidWord method.
            If the statement is true meaning not valid, 
            it will loop back to the top of the while loop 
            and ask for user to type in startWord again.
             */
            if(!isValidWord(startWord, myDictionary)){
                startWord = JOptionPane.showInputDialog(errorMessage1 + "\n\nEnter your 4 letter start Word");
                if (startWord == null){
                    IO.println("System Quit");
                    System.exit(0);
                }//End if
                
                //Since last input was invalid, errorOrNot becomes a number not equal to 0.
                errorOrNot = 1;
            }else{

                //Because the user input for start word was valid, errorOrNot becomes 0.
                errorOrNot = 0;

            /*
            What this while and else does:
            1. Only executes when user has typed in a valid start word.
            2. Get goal word
            3. Checks if goal word is valid, 
            if not, it changes errorOrNot to 1 to indicate that the last input was invalid,
            and also loops back to this while loop.
            */
                while(true){
                    if(errorOrNot == 0){
                        
                        //Get goal word
                        goalWord = JOptionPane.showInputDialog("Enter your 4 letter goal word");

                        //Exits if user presses cancel
                        if (goalWord == null){
                            IO.println("System Quit");
                            System.exit(0);
                        }
                    }else if(errorOrNot == 1){

                        //Get goal word
                        goalWord = JOptionPane.showInputDialog(errorMessage1 + "\n\nEnter your 4 letter goal word");

                        //Exits if user presses cancel
                        if (goalWord == null){
                            IO.println("System Quit");
                            System.exit(0);
                        }
                    }//End if-else

                    //If the goal word is invalid, it loops back to try and get a valid one.
                    if(!isValidWord(goalWord, myDictionary)){
                        goalWord = JOptionPane.showInputDialog(errorMessage1 + "\n\nEnter your 4 letter goal Word");
                        if (goalWord == null){
                            IO.println("System Quit");
                            System.exit(0);
                        }
                        errorOrNot = 1;
                    }else{

                        //Start word and goal word are successfully done and valid and exits while loop.
                        break;
                    }//End if-else
                }//End while
                return startWord + " " + goalWord;
            }//End if-else
        }//End While
    }//End getWordFromUser method

    public static boolean isValidWord(String wordToValidate, HashSet myDictionary){
        return myDictionary.contains(wordToValidate.toLowerCase());
    }//End isValidWord method

    /*
    What alternateTurns method does:
    1. Player 1 always start first
    2. The game alternates between player 1 and player 2.
    3. Checks whether inputs are valid through the method isValidWord.
    4. If input is invalid, it will replace the word with past word.
    5. Once start word equals goal word, it will print winner as well as how many valid moves it took.
     */
    public static void alternateTurns(String startWord, String goalWord, HashSet myDictionary){

        //Declare Variables
        int numberOfTurnsInTotal = 0;
        int playerTurn = 1;
        String cleanedMove = "";
        int errorOrNot = 0;
        char indexZero = 0;
        char indexOne = 0;
        char indexTwo = 0;
        char indexThree = 0;
        String stringCurrentWord = "";
        String move = "";
        char changeLetter;
        int index = 0;

        /*
        What is the purpose of this array?:
        I created this array so I can access the word and change individual characters,
        because string variables are immutable (unchangable)
        */
        int i = 0;
        char currentWord[] = new char[4];
        for(char letter :startWord.toCharArray()){
            currentWord[i] = letter;
            i += 1;
        }//End for loop

        //If any input is invalid, it replaces the characters with this.
        indexZero = currentWord[0];
        indexOne = currentWord[1];
        indexTwo = currentWord[2];
        indexThree = currentWord[3];

        //Puts current word into an actual string variable
        stringCurrentWord = new String(currentWord);
        String errorMessage1 = "Invalid, Please Try Again";

        //Checks whether the input that has changed the current word is in the dictionary, if not, it loops until you give it a valid input.
        while(!stringCurrentWord.equalsIgnoreCase(goalWord)){

            /*
            Purpose of this if:
            The first input does not have a past input, so its always 0.
            But once the first input is invalid, it loops back and runs the else.
            Where it prints a message error and tells you to input again.
            If user presses cancel, the program exits.
            */
            if(errorOrNot == 0){
                if(playerTurn % 2 != 0){
                    move = JOptionPane.showInputDialog("PLAYER 1, your current word is: " + stringCurrentWord + "." + "\nYour goal word is: " + goalWord + "." + "\nEnter an index and letter you wanna change: ");
                }else{
                    move = JOptionPane.showInputDialog("PLAYER 2, your current word is: " + stringCurrentWord + "." + "\nYour goal word is: " + goalWord + "." + "\nEnter an index and letter you wanna change: ");
                }//End if-else

                if(move == null){
                    IO.println("System Quit");
                    System.exit(0);
                }//End if
            }else{
                if(playerTurn % 2 != 0){
                    move = JOptionPane.showInputDialog(errorMessage1 + "\n\nPLAYER 1, your current word is: " + stringCurrentWord + "." + "\nYour goal word is: " + goalWord + "." + "\nEnter an index and letter you wanna change: ");
                }else{
                    move = JOptionPane.showInputDialog(errorMessage1 + "\n\nPLAYER 2, your current word is: " + stringCurrentWord + "." + "\nYour goal word is: " + goalWord + "." + "\nEnter an index and letter you wanna change: ");
                }//End if-else
                if(move == null){
                    IO.println("System Quit");
                    System.exit(0);
                }//End if
            }//End if-else

            errorOrNot = 0; 

            //Stores the exact user input without removing spaces so any extra spaces are caught as invalid.
            cleanedMove = move;
            /*
            What this if-else does:
            1. Double checks whether what ever users input is 3 characters long
            2. Checks whether the middle character or first index is a space
            3. If any of these expressions are false, it will automatically skip 
            the rest of the code and loop back.
            */
            if (cleanedMove.length() != 3) {
                errorOrNot = 1;
                continue;
            }else if(cleanedMove.charAt(1) != ' '){
                errorOrNot = 1;
                continue;
            }//End if-else

            //Gets the index. if ex: 0 g, index would be 0.
            index = Character.digit(cleanedMove.charAt(0), 10); //get index

            //Checks if the index is in the valid range of 0 and 3.
            if (index < 0 || index > 3) {
                errorOrNot = 1;
                continue;
            } //End if

            //Gets the letter, if ex: 0 g, changeLetter would be g. 
            changeLetter = cleanedMove.charAt(2); //get lettter

            /*
            Checks if the letter is the same as the letter in curren word.
            if false, it skips the rest of the code and loops back and changing
            the value of errorOrNot to 1.
            */
            if(currentWord[index] == Character.toLowerCase(changeLetter)){
                errorOrNot += 1;
                continue;
            }//End if

            //Updates current word while keeping it lowercased
            currentWord[index] = Character.toLowerCase(changeLetter); 

            //Puts current word into an actual string variable
            stringCurrentWord = new String(currentWord); 

            /*
            What does the following if-else do:
            1. Calls isValidWord method to check if myDictionary contains the current word. Loops back if not.
            2. Checks whether the current word has reached the goal word, if false goes to the next if else.
            3. Checks if myDictionary contains the current word. True? The current word becomes the past word. Called index.
            */
            if(!isValidWord(stringCurrentWord, myDictionary)){

                /* 
                When the expression is true, meaning that myDictionary does not contain 
                current word, it replaces current word to past word
                */
                switch(index){
                    case 0 -> currentWord[0] = indexZero;
                    case 1 -> currentWord[1] = indexOne;
                    case 2 -> currentWord[2] = indexTwo;
                    case 3 -> currentWord[3] = indexThree;
                }//End switch

                //Puts current word into an actual string variable
                stringCurrentWord = new String(currentWord);

                //Marks that the last input is invalid
                errorOrNot += 1;

                //Prints in the console which player did a mistake
                if(playerTurn % 2 != 0){
                    IO.println("Player 1 caused a 'mistake'.");
                }else{
                    IO.println("Player 2 caused a 'mistake'.");
                }//End if-else
            }else if(stringCurrentWord.equalsIgnoreCase(goalWord)){

                //Valid turn, so total goes up by 1
                numberOfTurnsInTotal += 1;

                //Check which player won.
                if(playerTurn % 2 == 0){
                    IO.println("Player 2 changed word to: " + stringCurrentWord);
                    IO.println("Start word: " + startWord);
                    IO.println("Goal word: " + goalWord);
                    IO.println("Congrats, player 2 has won the game. Total number of turns:" + numberOfTurnsInTotal);
                    JOptionPane.showMessageDialog(null, "Congrats, player 2 has won the game." + "\nTotal number of turns: " + numberOfTurnsInTotal + "\nStart word: " + startWord + "\nGoal word: " + goalWord);
                }else{
                    IO.println("Player 1 changed word to: " + stringCurrentWord);
                    IO.println("Start word: " + startWord);
                    IO.println("Goal word: " + goalWord);
                    IO.println("Congrats, player 1 has won the game. Total number of turns:" + numberOfTurnsInTotal);
                    JOptionPane.showMessageDialog(null, "Congrats, player 1 has won the game." + "\nTotal number of turns: " + numberOfTurnsInTotal + "\nStart word: " + startWord + "\nGoal word: " + goalWord);
                }//End if-else
                
                //Finish program and exits.
                System.exit(0);
            }else if (isValidWord(stringCurrentWord, myDictionary)) {

                //Updates current word to past word by replacing each indices character.
                indexZero = currentWord[0];
                indexOne = currentWord[1];
                indexTwo = currentWord[2];
                indexThree = currentWord[3];

                //Because last input was good and valid input, errorOrNot becomes 0.
                errorOrNot = 0;

                //Prints out which player changed the word.
                if(playerTurn % 2 != 0){
                    IO.println("Player 1 changed word to: " + stringCurrentWord);
                }else{
                    IO.println("Player 2 changed word to: " + stringCurrentWord);
                }

                //This is how it alternates turn.
                playerTurn += 1;

                //Valid turn so total goes up by 1.
                numberOfTurnsInTotal += 1;
            }
        }
    }//end alternateTurns method
}// Class Main1
