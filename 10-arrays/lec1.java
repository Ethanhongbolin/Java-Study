
public class lec1 {
    public static void main(){
        //e1();
        //e2();
        //e3();
        //e4();
        //e5();
        //e6();
        int[] values = {4,7,7,2};
        IO.println(indexOf(values, 7));
        IO.println(indexOf(values, 9));
    }

    public static void e1(){
        int[] scores = {88,92,75,100};
        IO.println("First: " + scores[0]);//88
        IO.println("Length: " + scores.length); // 4
        scores[2] = 80;
        IO.println("Third: " + scores[2]);//80
    }

    public static void e2(){
        int[] counts = new int[3];
        boolean[] finished = new boolean[2];
        String[] names = new String[2];
        IO.println(counts[0]);
        IO.println(finished[0]);
        IO.println(names[0]);
        counts[1] = 5;
        IO.println(counts[1]);

    }

    public static void e3(){
        int[] scores = {8, 5, 9};
        for (int index = 0; index < scores.length; index++) {
            IO.println(index + ": " + scores[index]);
            /*
            0: 8
            1: 5
            2: 9
            */
        }
    }

    public static void e4(){
        int[] scores = {3, 3, 4};
        int total = 0;
        for (int index = 0; index < scores.length; index ++) {
            total += scores[index];
            IO.println("Score " + (index + 1) + ": " + scores[index]);
        }
        IO.println("Total: "+ total);
        IO.println("Average: " + (double)total / (double)scores.length);
    }

    public static void e5(){
        int[] scores = new int[3];
        for (int index = 0; index < scores.length; index ++){
            IO.print("Score " + (index + 1) + ": ");
            scores[index] = Integer.parseInt(IO.readln());
        }
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        double average = (double) total / scores.length;
        IO.println("Total: " + total);
        IO.println("Average: " + average);
    }

    public static void e6(){
        int[] values = {-8, -3, -10};
        int maximum = values[0];
        for (int index = 1; index < values.length; index++) {
            if (values[index] > maximum) {
                maximum = values[index];
            }
        }
        IO.println("Maximum: " + maximum);
    }

    public static int indexOf(int[] values, int target) {
        for (int index = 0; index < values.length; index++) {
            if (values[index] == target) {
                return index;
            }
        }
        return -1;
    }
}

