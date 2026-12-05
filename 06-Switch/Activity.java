public class Activity {
    public static String getSeason(int m){
        switch(m){
            case 12:
            case 1:
            case 2:
                return "Winter";
            case 3:
            case 4:
            case 5:
                return "Spring";
            case 6:
            case 7:
            case 8:
                return "Summer";
            case 9:
            case 10:
            case 11:
                return "Fall";
            default:
                return "Sorry but the given number is not valid";
        }
    }
    void main(){
        IO.println(getSeason(Integer.parseInt(IO.readln("Give me a number from 1 to 12: "))));
    }
}
