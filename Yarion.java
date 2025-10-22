import java.util.Scanner;   //imports scanner class from java.util

public class Yarion {   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //It accepts inputs from users.
        System.out.println("Enter your year in number i.e. 2.");
        int year = input.nextInt();
        switch (year) { //It is an easy way to program instead of using the condtion 5tatement.
            case 1:
                System.out.println("The year is January.");
                break;
            case 2:
                System.out.println("The year is February.");
                break;
            case 3:
                System.out.println("The year is March.");
                break;
                 case 4:
                System.out.println("The year is April.");
               break;
                case 5:
                System.out.println("The year is May.");
                break;
                 case 6:
                System.out.println("The year is June.");
                break;
                 case 7:
                System.out.println("The year is July.");
                break;
                 case 8:
                System.out.println("The year is August.");
                break;
                 case 9:
                System.out.println("The year is September.");
                break;
                 case 10:
                System.out.println("The year is October.");
                break;
                 case 11:
                System.out.println("The year is November.");
                break;
                 case 12:
                System.out.println("The year is December.");
                break;
            default:
                System.out.println("Error");
                break;
        }
        input.close();
    }
}