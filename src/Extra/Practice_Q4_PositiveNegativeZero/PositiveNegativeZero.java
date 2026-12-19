package Extra.Practice_Q4_PositiveNegativeZero;

import java.util.Scanner;

public class PositiveNegativeZero{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = sc.nextInt(); // waits for an integer inputFound in java.util.Scanner, this method reads the next whole number (int) from an input source like the keyboard (System.in), a file, or a string.

        if(a>0){
            System.out.println(a + " is positive");
        }
        else if(a<0){
            System.out.println(a + " is negative");
        }
        else{
            System.out.println(a + " is zero");
        }
        sc.close();
    }
}