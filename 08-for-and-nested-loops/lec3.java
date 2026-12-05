public class lec3 {
    void main(){
        //2d Array
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6}
        };
        IO.println("Rows: " + grid.length);
        IO.println("Row 1 length: " + grid[1].length);
        IO.println("Selected: " + grid[1][2]);
        grid[1][1] = 50;
        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[row].length; col++){
                if (col > 0){
                    IO.print(" ");
                }
                IO.print(grid[row][col]);
            }
            IO.println();
        }
    }
}
