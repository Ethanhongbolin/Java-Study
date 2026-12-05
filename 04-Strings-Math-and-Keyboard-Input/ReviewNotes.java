public class ReviewNotes {
    public static void main(String[] args) {
        // byte number_One = Byte.parseByte(IO.readln("Enter your first number: "));

        // byte number_Two = Byte.parseByte(IO.readln("Enter your second number: "));

        // byte total = (byte)(number_One + number_Two);
        // IO.println(total);

        // byte num = 5;

        // String num_Text = String.valueOf(num);

        // byte number1 = Byte.parseByte(IO.readln("Give me first number"));
        // byte number2 = Byte.parseByte(IO.readln("Give me second number"));
        // byte sum = (byte) (number1 + number2);
        // IO.println(sum);
        


        String Ethan = "Ethan Lin";
        IO.println(Ethan.length()); //9

        String Lebron = "     Lebron James.    ";
        IO.println(Lebron.trim()); //Lebron James

        String Goat = "Goat";
        IO.println(Goat.toUpperCase()); //GOAT

        String LOWERCASE = "LOWERCASE";
        IO.println(LOWERCASE.toLowerCase());

        String mj = "Micheal Jordan";
        IO.println(mj.contains("o")); 

        String wow = "WOW1";
        IO.println(wow.charAt(3));

        String sc = "Steph Curry";
        IO.println(sc.indexOf("C"));

        String hello = "Hello World";
        IO.println(hello.substring(3,10));
    }
}
