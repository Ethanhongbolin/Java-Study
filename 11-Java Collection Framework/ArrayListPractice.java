//Must import 
import java.util.ArrayList;

public class ArrayListPractice {

    void main(){
        //Creating a String Array List
        ArrayList<String> nbaPlayers = new ArrayList<String>();

        //Adding elements
        nbaPlayers.add("Steph Curry");
        nbaPlayers.add("Lebron James");
        nbaPlayers.add("Kevin Durant");
        nbaPlayers.add(null);

        //Adding by specific index
        nbaPlayers.add(0, "Micheal Jordan");

        //Print object
        IO.println(nbaPlayers);

        //Access to an element
        String player1 = nbaPlayers.get(0);
        IO.println(player1);

        IO.println(nbaPlayers.get(1));

        //Change or modify an element

        nbaPlayers.set(4, "Yao Ming");
        
        IO.println(nbaPlayers);

        //Remove or delete
        nbaPlayers.remove("Yao Ming"); //must be exact same string 
        IO.println(nbaPlayers);

        //Finding the size of the list, like counting how many elements the list has
        IO.println(nbaPlayers.size());// this would say 4 because the list has 4 elements.

        //Clearing everything in the list
        nbaPlayers.clear();
        IO.println(nbaPlayers); //prints [] with nothing in it after the clear
        IO.println(nbaPlayers.size()); // prints 0

        //Add back the elements
        nbaPlayers.add("Micheal Jordan");
        nbaPlayers.add("Lebron James");
        nbaPlayers.add("Steph Curry");
        nbaPlayers.add("Kevin Durant");

        IO.println(nbaPlayers);

        //Looping Through an ArrayList
        //Method 1
        for(int i = 0; i < nbaPlayers.size(); i++){
            IO.println(nbaPlayers.get(i));
        }

        IO.println("------------------------------");

        //Method 2
        for(String i: nbaPlayers){
            IO.println(i);
        }

        //isEmpty

        IO.println(nbaPlayers.isEmpty());

        IO.println("------------------------------");
        IO.println("--------Integer Types---------");
        IO.println("------------------------------");


        ArrayList<Integer> ID = new ArrayList<>();

        ID.add(2);
        ID.add(4);
        ID.add(7);
        ID.add(9);

        IO.println(ID);

        IO.println("------------------------------");
        IO.println("--------Boolean Types---------");
        IO.println("------------------------------");

        ArrayList<Boolean> trueFalse = new ArrayList<>();

        trueFalse.add(false);

        IO.println(trueFalse);
    
    
    }    
}
