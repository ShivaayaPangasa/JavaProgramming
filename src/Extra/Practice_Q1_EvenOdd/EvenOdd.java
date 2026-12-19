package Extra.Practice_Q1_EvenOdd;

import java.util.Scanner;

public class EvenOdd{
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        boolean isEven;

        if(x % 2 == 0){
            isEven = true;
        }

        else{
            isEven = false;
        }

        System.out.println(isEven);

        sc.close();

    }
}