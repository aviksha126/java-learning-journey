import java.util.Scanner;
public class pattern4 {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n= sc.nextInt();
        for(int i=0;i<=n;i++)
        {
            for (int j = 1; j <= i; j++)
                System.out.print(i + " ");
            System.out.println();
        }
    }
}
