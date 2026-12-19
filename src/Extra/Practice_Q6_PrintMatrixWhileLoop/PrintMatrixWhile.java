package Extra.Practice_Q6_PrintMatrixWhileLoop;

public class PrintMatrixWhile{
    public static void main(String[] args){

        int i=1;
        while(i<=3){
            int j=1;
            while(j<=3){
                System.out.print(i*j + " "); // print() prints without moving to a new line
                j++; // Move to the next column
            }
            System.out.println(); // println() prints and then moves to a new line
            i++; // Move to next row 
        }
    }
}

//Output:
// 1 2 3 
// 2 4 6 
// 3 6 9 