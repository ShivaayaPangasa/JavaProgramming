package Extra.Practice_Q3_MaxOfThree;
import java.util.Scanner;

public class MaxOfThree{
    public static void main(String[] args){
        int largest;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        System.out.println("Enter third number: ");
        int c = sc.nextInt();

        if(a>=b && a>=c){
            largest = a;
        }
        else if(b>=a && b>=c){
            largest = b;
        }
        else{
            largest = c;
        }
        System.out.println("Largest number is: " + largest);
        sc.close();
    }
}

/* Time complexity: O(1)
We always read three numbers and perform a fixed number of comparisons. It doesn't matter whether the numbers are 
10 or 10 million.

Space complexity: O(1)
We only store three input values and one maximum variable. The amount of additional memory does not grow with the 
input size. */