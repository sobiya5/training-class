package core;

public class SwitchExample1 {

public static void main(String[] args) {
        int category = 8;

        switch (category) {
            case 1 -> System.out.println("40%");
            case 2 -> System.out.println("50%");
            case 3 -> System.out.println("60%");
            default -> System.out.println("15%");
        }
    }
}
