
public class Lec1 {
    void main(){

        int ticket = 1;

        while (ticket <= 4){
            IO.println("Ticket " + ticket);
            ticket = ticket + 1;
        }

        IO.println("Printing finished. ");


        int entry = 1;
        int sum = 0;

        while (entry <= 4) {
            IO.println("Number " + entry + ": ");
            int value = Integer.parseInt(IO.readln());
            sum += value;
            entry ++;
        }

        IO.println("Sum: " + sum);

        int number = 1;

        do{
            IO.println(number);
            number++;
        } while (number <= 3);

        IO.println("After: " + number);


        int number1 = 1;
        while (number1 <= 5) {
            if (number1 <=5){
                break;
            }
            IO.println(number1);
            number++;
        }
        IO.println("After: " + number1);
        
    }
}
