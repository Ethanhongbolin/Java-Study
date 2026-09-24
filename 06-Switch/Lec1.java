

public class Lec1 {
    void main(){
        String command = "save";

        if (command.equals("open")) {
            IO.println("Opening File");
        } else if (command.equals("save")) {
            IO.println("Saving file");
        } else if (command.equals("quit")) {
            IO.println("Closing program");
        } else {
            IO.println("Unknown command");
        }

        switch (command) {
            case "open":
                IO.println("Opening file");
                break;
            case "save":
                IO.println("Saving file");
                break;
            case "quit":
                IO.println("Closing program");
                break;
            default:
                IO.println("Unknown command");
        }
        
        int choice = 1;
        //no break so it excute both cases.
        switch (choice) {
            case 1:
                IO.println("New game");
            case 2:
                IO.println("Load game");
                break;
            default:
                IO.println("Invalid choice");
        }

        //Intentional grouping

        int month = 2;
        String season;
        switch (month){
            case 12:
            case 1:
            case 2:
                season = "Winter";
                break;
            case 3:
            case 4:
            case 5:
                season = "Spring";
                break;
            default:
                season = "Unknown";
        }
        IO.println(season);

        int choice1 = 2;

        //Group labels with commas
        switch (choice1) {
            case 1 -> IO.println("View account");
            case 2 -> IO.println("Make payment");
            case 3 -> IO.println("Context support");
            default -> IO.println("Invalid choice");
        }

        int day = 6;

        switch (day) {
            case 1, 2, 3, 4, 5 -> IO.println("Weekday");
            case 6, 7 -> IO.println("Weekend");
            default -> IO.println("Invalid day");
        }

        //Use a block for several statements.

        String command1 = "status";
        
        switch (command1) {
            case "start" -> IO.println("Starting service");
            case "status" -> {
                IO.println("Service status");
                IO.println("Running");
            }
            case "stop" -> IO.println("Stopping service");
            default -> IO.println("Unknown command");
            
        }
        //Stores the result switch(month1) into season 1
        int month1 = 4;
        String season1 = switch (month1){
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Autumn";
            default -> "Unknown";
        };

        IO.println("Season: " + season1);


        //Multi-statement expression case and yield
        int statusCode = 500;

        String message = switch (statusCode){
            case 200 -> "OK";
            case 400 -> "Not found";
            default -> {
                IO.println("Unhandled status: " + statusCode);
                yield "Other error";
            }
        };

        IO.println("Message: " + message);

        //Using if then using switch
        //*************************************//
        int status = 0;
        int rain_fall_mm = 123;

        if (rain_fall_mm > 200){
            status = 1;
        }
        else if (rain_fall_mm > 100 && rain_fall_mm <= 200){
            status = 2;
        }
        else if (rain_fall_mm > 50 && rain_fall_mm <= 100){
            status = 3;
        }
        else{
            status = 0;
        }
        switch(status){
            case 0:
                IO.println("Situation not listed");
                break;
            case 3:
                IO.println("Little to no rain");
                break;
            case 2:
                IO.println("Normal rain");
                break;
            case 1:
                IO.println("Heavy rain");
                break;
            default:
                IO.println("Status code not available ");
                break;
        }
        //**************************************** */

        //any switch storing value into message needs to have a yield inside default.
        int statusCode2 = 500;
        String message2 = switch (statusCode2) {
            case 200 -> "OK";
            default -> {
                IO.println("Unknown status");
                yield "Other error";
            }
        };
        IO.println(message2);
    }
}


