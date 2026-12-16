
import java.util.*;
class Armstrong_Number{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int temp=n;
        int res=0;

        while(temp>0){
            res++;
            temp/=10;
        }
        temp=n;
        int sum=0;
        while(temp>0){
            int digit = temp%10;
            sum+=(int)Math.pow(digit,res);
            temp/=10;
        }
        System.out.println("Number of digits: "+res);
        System.out.println("Armstrong sum: "+ sum);
        if(sum==n){
            System.out.println(n + " is an Armstrong number.");
            
        }else{
            System.out.println(n + " is not an Armstrong number.");
        }
    }
}