public class lec3 {
    void main(){
    int score = Integer.parseInt(IO.readln("Give me a number: "));
    while(!isValidScore(score)){
        IO.println("Out of range." );
        score = Integer.parseInt(IO.readln("Give me a number: "));
    }
    
    }
    public static boolean isValidScore(int score){
        return (score > 100 || score < 0) ? false : true;
        
    }
}
