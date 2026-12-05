
public class Main {
    void main(){
        int[][] list = new int[10][10];
        randomNumberFill(list);
        print2DArray(list);
        IO.println(findSum(list));

    }
    public static void randomNumberFill(int[][] list){
        for(int i = 0; i < list.length; i++){
            for(int x = 0; x < list[i].length; x++){
                list[i][x] = (int)(Math.random() * 10);
            }
        }
    }
    public static void print2DArray(int[][] list){
        for(int i = 0; i < list.length; i++){
            for(int x = 0; x < list[i].length; x ++){
                IO.print(list[i][x]);
                IO.print(" ");
            }
            IO.println(" ");
        }
    }

    public static int findSum(int[][]list){
        int sum = 0;
        for (int i = 0; i < list.length; i++){
            for(int x = 0; x < list[i].length; x++){
                sum += list[i][x];
            }
        }
        return sum;
    }
}
