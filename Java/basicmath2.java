import java.util.Scanner;
public class basicmath2 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int n= sc.nextInt();
        int l=n;
        int a=n;
        int c=0;
        while(l!=0){
            int d= l%10;
            c++;
            l/=10;
        }
        int s=0;
        while(a!=0){
            int b= a%10;
             s+= Math.pow(b,c);
             a/=10;
        }
        if(s==n)
            System.out.println("armstrong number");
        else
            System.out.println("not an armstrong number");
    }
}
