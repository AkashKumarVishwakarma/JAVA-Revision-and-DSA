import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Please Enter your age : ");
//        int age = sc.nextInt();
//
//        if (age >= 18){
//            System.out.println("You can vote.");
//        }else {
//            System.out.println("You can't vote.");
//        }

        /*
        System.out.println("Please Enter a number: ");
        int num = sc.nextInt();

        if (num%2 == 0){
            System.out.println("Even Number.");
        }else {
            System.out.println("Odd Number.");
        }
        */

        /*
        System.out.print("Please enter first number :");
        int first_number = sc.nextInt();
        System.out.print("Now, enter second number :");
        int second_number = sc.nextInt();

//        if(first_number == second_number) {
//            System.out.println("Equal.");
//        }else{
//            if (first_number > second_number){
//                System.out.println("First is greater.");
//            } else{
//                System.out.println("Second is greater.");
//            }
//        }

        if(first_number == second_number){
            System.out.println("Both number are Equal");
        } else if (first_number > second_number) {
            System.out.println("First number is greater");
        }
        else {
            System.out.println("Second number is greater");
        }

         */

        /*
        System.out.print("Please enter number between 1 - 3 : ");
        int button = sc.nextInt();

        if(button == 1)
            System.out.println("Hello");
        else if(button == 2)
            System.out.println("Namaste");
        else if(button == 3)
            System.out.println("Bonjour");
        else
            System.out.println("Invalid Button");

         */


        //Switch Statement  *******************************************************

        System.out.print("Please enter number between 1 -3 : ");
        int button = sc.nextInt();

        switch (button){
            case 1:
                System.out.println("Hello");
                break;
            case 2:
                System.out.println("Namaste");
                break;
            case 3:
                System.out.println("Bonjour");
                break;
            default:
                System.out.println("Invalid Button");
        }





    }
}
