package core;

public class SwitchExample2 {

public static void main(String[] args) {
        String WEEK = "MOM";

       
        String MESSAGE = switch (WEEK) {
            case "MOM" -> "WORKING DAY";
            default -> "NOT A VALID WEEK";
        };

        
        WEEK = "SAT";

        
        String A = switch (WEEK) {
            case "MOM" -> {
                yield "A WORKING DAY";
                
            }
            default -> {
                yield "HOLIDAY";
            }
        };

        
        System.out.println(MESSAGE);
        System.out.println(A);
    }
}
