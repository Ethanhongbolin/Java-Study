public class activity2 {
    void main(){
        String favFood = IO.readln("Whats your favourite food: ");
        switch(favFood){
            case "Pizza" -> IO.println("Nice me too");
            case "Hamburger" -> IO.println("Nice");
            default -> IO.println("Damn");
        }
    }
}
