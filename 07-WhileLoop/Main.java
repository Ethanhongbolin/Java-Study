/****************************************************************************
* Name:        MontyHall
* Author:      converted to Java by Lara Wear
*              originally published in Schaum's Outline of Programming with C++
*              by John R. Hubbard, Copyright McGraw-Hill, 1996.
* Date:        Dec 24, 2004
* Purpose:     Simulates a TV game show called Let's Make a Deal.  Also
*              a popular mathematical problem.
*****************************************************************************/
import javax.swing.*;
public class Main {
   public static void main(String args[]){
       // declare variables
       int car = 0;            // door behind which car is stored
       int choice = 0;         // user guess
       int open = 0;           // open door number
       int option = 0;         // option to open new door
       int wins = 0; //wins
       int plays = 0;
       String playAgain = "";
       String answer;        // user response
       String input;
       String output;
     
       while(true) {
         
           // display introduction
		   
           output = "This is the Monty Hall Game.\nYou see three doors " +
                    "before you. One of them has a new car behind it.\n" +
                    "You will choose one of the doors. Then, before you " +
                    "get to see which\ndoor has the  car behind it, Monty " +
                    "will give you the chance to change\nyour choice after " +
                    "showing you that one of the other doors has\nnothing " +
                    "behind it.\n";
           JOptionPane.showMessageDialog(null, output);
      
           car = (int)(Math.random()*3) + 1;                // random integer from 1 to 3
      
           // user chooses a door
           while (true) {
               try{
          
                   input = JOptionPane.showInputDialog ("Which door do you choose (1|2|3): ");
                   choice = Integer.parseInt(input);
              
                   // set door values
                   if (car == 1 && choice == 1) {
                       open = 3; option = 2;
                       break;
                   } else if (car == 1 && choice == 2) {
                       open = 3; option = 1;
                       break;
                   } else if (car == 1 && choice == 3) {
                       open = 2; option = 1;
                       break;
                   } else if (car == 2 && choice == 1) {
                       open = 3; option = 2;
                       break;
                   } else if (car == 2 && choice == 2) {
                       open = 1; option = 3;
                       break;
                   } else if (car == 2 && choice == 3) {
                       open = 1; option = 2;
                       break;
                   } else if (car == 3 && choice == 1) {
                       open = 2; option = 3;
                       break;
                   } else if (car == 3 && choice == 2) {
                       open = 1; option = 3;
                       break;
                   } else if (car == 3 && choice == 3) {
                       open = 2; option = 1;
                       break;
                   } else if (choice != 1 && choice != 2 && choice != 3){
                       JOptionPane.showMessageDialog(null, "Invalid option, please choose 1 or 2 or 3");
                   }
               } catch(NumberFormatException e){
                   JOptionPane.showMessageDialog(null, "You cant do that. Invalid");
               }


           }
           // provide user option to change doors
           answer = JOptionPane.showInputDialog ( "Monty shows that there is no car behind door number " +
                                                open  + ".\nDo you want to change your choice to door number "  +
                                                + option + "? (y|n): ");
           // process the user's answer
           answer = answer.toLowerCase();
           if (answer.equals("y") || answer.equals("yes") || answer.equals("Yes") || answer.equals("Y")) {
               choice = option;
           } // if
      
           // determine if won
           output =  "Door number " + car + " has the car behind it.\nSince your final choice was door number " + choice;
           if (choice == car) {
               output += ", you won the car!\n";
               wins += 1;
               plays += 1;
           } else {
               output += ", you did not win.\n";
               plays += 1;
           }
           // display results
           JOptionPane.showMessageDialog(null, output);
      
         
         
           playAgain = JOptionPane.showInputDialog(null, "Do you wanna play again? ");
           if (playAgain.equals("y") || playAgain.equals("yes") || playAgain.equals("Y") || playAgain.equals("Yes")) {
           }else {
               JOptionPane.showMessageDialog(null, "Wins: " + wins);
               JOptionPane.showMessageDialog(null, "Win rate: " + ((double)wins / (double)plays) * 100 + "%");
               System.exit(0);
           }
       }
   } // main
} // MontyHall




