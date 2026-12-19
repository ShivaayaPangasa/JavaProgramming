package Extra.Practice_Q2_Sum;

import java.util.Scanner; //Scanner is a Java class that helps us read input from the user.

public class Sum{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in); //creating a Scanner object named sc to read what we type
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter second number: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("Sum is: " + sum);

        sc.close(); //This closes the Scanner after we're finished reading input.

    }

}