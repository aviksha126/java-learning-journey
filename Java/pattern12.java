import java.util.Scanner;
public class pattern12 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j= 'A'; j<= 'A'+i; j++)
               System.out.print((char)j);
                System.out.println();


            }

        }
    }

