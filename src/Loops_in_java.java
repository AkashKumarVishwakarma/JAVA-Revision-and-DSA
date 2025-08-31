import java.util.Scanner;

public class Loops_in_java {
    public static void main(String[] args) {


//        for (int counter = 0; counter<=10; counter++){
//            System.out.print(counter+" ");
//        }

        /*
        int i=12;

        while(i<11){
            System.out.print(i+" ");
            i++;
        }

        do {
            System.out.print(i+" ");
            i++;
        }while (i<11);


         */


        /*
        // Question == Print the sum of First n Natural Numbers.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of turns : ");
        int turn = sc.nextInt();

        int sum = 0;

        for (int i=1; i<= turn; i++){
            sum = sum + i;
        }
        System.out.println("Sum of first "+turn+" natural number = "+ sum);

         */


        // Question == Print the table of a number input by the user.

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which table need: ");
        int number = sc.nextInt();

        for (int i = 1; i<=10; i++){
            System.out.println(number+" X "+i+" = "+ (i*number));
        }



    }
}
