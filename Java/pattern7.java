import java.util.Scanner;
public class pattern7 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n = sc.nextInt();
        int a=n;
        for (int i = 0; i<n; i++)
        {
            for (int j = 0; j<=i;j++)
                System.out.print(" ");
            for(int k= a*2-1; k>=1;k--)
            {
                System.out.print("* ");

            }
            System.out.println();
            a--;
        }
    }
}
