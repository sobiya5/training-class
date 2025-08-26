package ok;

import java.util.InputMismatchException;
import java.util.Scanner;

enum MonthEnum {
    JANUARY, 
    FEBRUARY, 
    MARCH, 
    APRIL, 
    MAY, 
    JUNE, 
    JULY, 
    AUGUST, 
    SEPTEMBER, 
    OCTOBER, 
    NOVEMBER, 
    DECEMBER
}

public class Monthss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.print("Enter number of days: ");
            int inputDays = sc.nextInt();

            if (inputDays != 28 && inputDays != 30 && inputDays != 31) {
                throw new IllegalArgumentException("Not a valid month");
            }

            System.out.println("Months with " + inputDays + " days:");

            boolean found = false;
            for (MonthEnum month : MonthEnum.values()) {
                int days = 0;
                switch (month) {
                    case JANUARY:
                    case MARCH:
                    case MAY:
                    case JULY:
                    case AUGUST:
                    case OCTOBER:
                    case DECEMBER:
                        days = 31;
                        break;
                    case APRIL:
                    case JUNE:
                    case SEPTEMBER:
                    case NOVEMBER:
                        days = 30;
                        break;
                    case FEBRUARY:
                        days = 28; 
                        break;
                }

                if (days == inputDays) {
                    System.out.println(month);
                    found = true;
                }
            }

            System.out.println("Program executed successfully.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Will print: Not a valid month
        } finally {
            sc.close();
        }
    }
}
