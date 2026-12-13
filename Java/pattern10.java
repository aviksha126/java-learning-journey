import java.util.*;
public class pattern10 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (i % 2 == 1) {
                    if (j % 2 == 0)
                        System.out.print(0);
                    else
                        System.out.print(1);
                }
                else
                {
                    if (j % 2 == 0)
                        System.out.print(1);
                    else
                        System.out.print(0);
                }
            }
            System.out.println();
        }
    }
}
