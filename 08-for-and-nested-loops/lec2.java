public class lec2 {
    void main(){
        e1();
        e2();
    }

    public static void e1(){
        //skip number 3
        for (int number = 1; number <= 5; number ++){
            if (number == 3){
                continue;
            }
            IO.println(number);
        }
        IO.println("Done. ");
    }

    public static void e2(){
        for(int row = 1; row <= 2; row++){
            for(int column = 1; column <= 3; column++) {
                if (column == 2){
                    break;
                }
                IO.println(row + ":" + column);
            }
            IO.println("Row " + row + " finished");
        }
    }
}
