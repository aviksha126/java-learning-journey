import java.util.Scanner;
public class pattern15 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows");
        int n = sc.nextInt();
        for (int i = 0; i <n; i++) {
            for (int j = 0; j< n-i; j++) {
                System.out.print(" ");
            }
           char a= 'A';
            int b= i;
            for(int k=1;k<=2*i+1;k++){
                System.out.print(a+ " ");
                if(k<=b)
                    a++;
               else
                   a--;
            }
            System.out.println();

        }
    }
}
