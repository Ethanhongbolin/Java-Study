public class practice {
    void main(){
        
        String operation = IO.readln("What function would you like to do?: +/-/*// ");
        

        String message = switch (operation){
            case "+" -> "Plus";
            case "-" -> "Minus";
            default -> {
                IO.println("Unhandled status: " + operation);
                yield "Other error";
            }
        };
        IO.println(message);
    }
}
