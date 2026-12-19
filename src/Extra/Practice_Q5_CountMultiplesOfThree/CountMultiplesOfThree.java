package Extra.Practice_Q5_CountMultiplesOfThree;

import java.util.Scanner;

public class CountMultiplesOfThree{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int count = 0;

        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        for(int i = 1; i<=n;i++){
            if(i%3==0){
                count++;
            }
        }
        System.out.println("Count of multiples of 3 :"+ count);

        sc.close();
    }
}

/*4. Complexity
- Time: \(O(n)\) — the loop checks each integer from 1 through N.
- Auxiliary space: \(O(1)\) — only a fixed number of variables are used.*/