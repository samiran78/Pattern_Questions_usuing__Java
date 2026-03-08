import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern3(n);
    }

    private static void pattern3(int n) {
        //outer loop
        for(int row=1;row<=n;row++){
            //inner loop
            //print spaces
            for(int space=1;space<=n-row;space++){
                System.out.print(" ");
            }
            for(int col=1;col<=row;col++){
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}
