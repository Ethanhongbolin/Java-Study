public class lec {
    void main(){
        e1();
        e2();
        e3();
        e4();  
        e5();  
        e6();
        e7();
    }
    public static void e1(){
        // for (int ticket = 1; ticket <= 3; ticket += 1){ //1st step - create counter, 2nd step, check condition, 3rd step, excute body, 4th step, update counter 
        //     IO.println("Ticket " + ticket);
        // }
        // IO.println(ticket);   wont work because of scope

        int ticket = 0;
        IO.println(ticket);
        for (ticket = 1; ticket <= 3; ticket += 1){ //1st step - create counter, 2nd step, check condition, 3rd step, excute body, 4th step, update counter 
            IO.println("Ticket " + ticket);
        }

        IO.println(ticket);
        IO.println("Finished");
    }
    public static void e2(){
        String text = "Java";
        for (int index = 0; index < text.length(); index++){
            IO.println(index + ": " + text.charAt(index));
        }   
    }

    public static void e3(){
        String text = "Java and Ada";
        int counter = 0;
        for(int index = 0; index < text.length(); index++){
            
            if (text.charAt(index) == 'a'){
                counter ++;
            }
        }
        IO.println("Number of 'a': " + counter);
        
    }

    public static void e4(){
        String text = "Java";
        for(int length = text.length() - 1; length > -1; length -- ){
            IO.print(text.charAt(length));
        }
        IO.println("");
    }

    public static void e5(){
        for (int row = 1; row <=2; row ++){
            for(int column = 1; column <= 3; column ++){
                IO.println("{" + row + ", " + column + ")");
            }
            IO.println("Finished row " + row);
        }
    }

    public static void e6(){
        for (int row = 1; row <=2; row ++){
            for(int column = 1; column <= 3; column ++){
                IO.print("*");
            }
            IO.println();
        }
    }

    public static void e7(){
        for (int row = 1; row <= 4; row++){
            for(int column = 1; column <= row; column ++ ){
                IO.print("*");
            }
            IO.println();
        }
    }
}
