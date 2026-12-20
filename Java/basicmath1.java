import java.util.Scanner;
public class basicmath1 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number:");
        int n= sc.nextInt();
        int l=n;
        int c=0;
        while(l!=0) {
            int d = l % 10;
            c++;
            l /= 10;
        }
        int max= (int)(n / Math.pow(10,c));
        while (n!=0){
            int f = n % 10;
            if (f > max)
                max = f;
            n/=10;
        }
        System.out.println(max);
    }
}
