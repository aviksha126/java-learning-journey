import java.util.Scanner;
public class pattern13 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n = sc.nextInt();
        for(int i=n-1;i>=0;i--){
            for(int j= 'A'; j<= 'A'+i; j++)
                System.out.print((char)j);
            System.out.println();


        }

    }
}

