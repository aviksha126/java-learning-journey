import java.util.*;
public class pattern6 {
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n= sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=n-1;j>=i;j--)
                System.out.print(" ");
            for(int k=1;k<= i*2-1;k++)
                System.out.print("* ");
            System.out.println();
        }
    }
}
