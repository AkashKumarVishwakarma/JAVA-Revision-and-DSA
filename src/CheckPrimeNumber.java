import java.util.Scanner;

public class CheckPrimeNumber {
    public static void main(String[] args) {

        // Question == Print all even Numbers till n.
        /*
        Scanner sc = new Scanner(System.in);

        System.out.print("Please, Enter a number: ");
        int number = sc.nextInt();

        for (int i =1; i<=number; i++){
            if(i%2 == 0){
                System.out.print(i+" ");
            }
        }

         */

        // Question == Run
//        for (; ;){
//            System.out.println("DSA with JAVA");
//        }


        // Question == Make a menu-driven program. The user can enter 2 numbers, either 1 or 0.
        // if the user enters 1 then keep taking input from the user for a student's marks(out of 100).
        // if they enter 0 then stop.
//                Marks >= 90 -> "This is Good"
//                89 >= Marks >= 60 -> "This is also Good"
//                59 >= Marks >= 0 -> "This is Good as well"



        /*
        Scanner sc = new Scanner(System.in);
        int value, marks;

        do {
            System.out.print("Enter marks of student out of 100 : ");
            marks = sc.nextInt();
            System.out.print("Enter 0 for exit and 1 for continue: ");
            value = sc.nextInt();
        }while(value != 0);

        if (marks >= 90){
            System.out.println("This is Good");
        } else if (marks>=60 && marks<=89) {
            System.out.println("This is also Good");
        } else if (marks>=0 && marks<=59) {
            System.out.println("This is Good as well");
        }

         */


        // Question == Print if number is prime or not (Input n from the user).

        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number : ");
        int number = sc.nextInt();

        boolean prime = true;

        if (number == 0 || number == 1) {
            prime = false;
        } else {
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        if (!prime) {
            System.out.println("Not Prime Number");
        } else {
            System.out.println("Prime Number");
        }


    }
}
