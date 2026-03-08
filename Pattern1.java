import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern1(n);
    }

    private static void pattern1(int n) {
   //outer loop.. how many lines
        for(int row =1;row<=n;row++){
            //for every row, run the col
            for(int col=1;col<=row;col++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}
