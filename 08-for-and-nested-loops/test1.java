public class test1 {
    void main(){
        int rows = 4;
        for(int row = 1; row <= rows; row++){
            int width = rows - row + 1;
            for(int column =1; column <= width; column++) {
                IO.print("*");
            }
            IO.println();
        }
    }
}
