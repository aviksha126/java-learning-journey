import java.util.Scanner;
public class pattern16 {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int n= sc.nextInt();
        int a= 'A';
        for(int i=n;i>=0 ;i--){
            for( int j= a+i ;j<a+n-1 ;j++){
                System.out.print((char)j);
            }
            System.out.println();
        }
    }
}
