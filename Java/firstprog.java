 import java.util.Scanner;
class firstprog {
     public static void main() {

Scanner sc = new Scanner(System.in);
         System.out.println("enter the number:");
         int n = sc.nextInt();
         for (int i = 0; i < n; i++) {
             for (int j = 0; j < n; j++) {
                 System.out.print("*  ");
             }
             System.out.println();
         }
     }
 }
