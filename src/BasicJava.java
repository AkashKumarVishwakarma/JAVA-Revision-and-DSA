import java.util.Scanner;
public class BasicJava {
    public static void main(String  []args){
//        System.out.println("Hello World!");
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        //nextInt()
//        //nextFloat()
//        //nextDouble()
//        System.out.println(name);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :");
        int a = sc.nextInt();
        System.out.print("Enter second number :");
        int b = sc.nextInt();

        int sum = a+b;
        System.out.print("Sum of a and b = " + sum);

    }
}
