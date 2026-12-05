public class Main{
    void main(){
        String[][] classroom = new String[3][3];
        for(int i = 0; i < classroom.length; i++){
            for(int x = 0; x < classroom[i].length; x++){
                classroom[i][x] = "-";
                IO.print("-");
            }
            IO.println("");
        }
        printBoard(classroom);
        
    }
    public static void printBoard(String[][] board){
        int o = 0;
        for(int i = 0; i < board.length; i++){
            for(int x = 0; x < board[i].length; x++){
                if (o % 2 == 0){
                    board[i][x] = "x";
                    IO.print("x");
                    o += 1;
                }else{
                    board[i][x] = "o";
                    IO.print("o");
                    o += 1;
                }
            }
            IO.println("");
            
        }
    }
}