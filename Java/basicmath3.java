import java.util.Scanner;
class Solution {
    public static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number:");
        int n= sc.nextInt();
        int s=0;
        int l=n;
        for(int i=1; i<n; i++){
            if(l%i==0)
                s+=i;
        }
        if(s==n)
            System.out.println("true and perfect");
        else
            System.out.println("false and not perfect");

    }
}
