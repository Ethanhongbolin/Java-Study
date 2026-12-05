import java.util.Arrays;
public class lec2 {
    public static void main(){
        //e1();
        //e2();
        // int[] values = {4, 7, 7, 2};
        // IO.println(indexOf(values, 7));
        // //IO.println(indexOf(values, 9));
        // indexOf(values,7);
        notCopy();
        independentCopy();
    }

    public static void e1(){
    //     int[] list = {-3,-2,-5,5,67,-10,2,-300};
    //     int smallestNumber = 0;
    //     for(int n = 0; n < list.length; n++){
    //         if (list[n] < smallestNumber){
    //             smallestNumber = list[n];
    //         }
    //     }
    //     for(int num:list){
    //         IO.print(num + " ");
    //     }
    //     IO.println("");
    //     IO.println("The smallest number is: " + smallestNumber);
    // }

    public static void e2(){
        int[] list = {1,2,3,9,-3,-2,-4,5,2-10,15};
        int swapValue = 0;
        for(int n = 0; n < list.length; n++){
            for(int s = 0; s < list.length - 1; s++){
                if(list[s] > list[s + 1]){
                    swapValue = list[s];
                    list[s] = list[s+1];
                    list[s+1] = swapValue;
                }
            }
        }
        for (int num : list) {
             IO.print(num + " ");
        }
        IO.println("");
    }

    // public static int indexOf(int[] values, int num){ 
    //     for (int n: values){
    //         if (n == num){
    //             return num;
    //         }
    //     } 
    //     return -1;
    // }

    public static int indexOf(int[] values, int num){
        for(int index = 0; index < values.length; index ++){
            if(values[index] == num){
                return index;
            }
        }
        return -1;
    }
    
    public static void notCopy(){
        int[] first = {1,2,3};
        int[] second = first;
        second[0] = 99;
        IO.println(first[0]);
        IO.println(first == second);
    }

    public static void independentCopy(){
        int[] first = {1, 2, 3};
        int[] copy = Arrays.copyOf(first, first.length);
        IO.println(first == copy);
        IO.println(Arrays.equals(first, copy));
        copy[0] = 99;
        IO.println(Arrays.toString(first));
        IO.println(Arrays.toString(copy));
    }
}
