import java.util.*;
class reverse{
    private static long reversenumber(long num){
        long rev=0;
        while(num>0){
            rev=rev*10 + num%10;
            num=num/10;
        }
        return rev;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        long n= sc.nextLong();
        int steps=0;

        while(n!=reversenumber(n)){
            steps++;
            long rev=reversenumber(n);
            long newtoken=n+rev;
            System.out.println("Step "+ steps + ": " + n + " + " + rev + " = " + newtoken);
            n=newtoken;
        }
        System.out.println("Lucky token: " + n);
        System.out.println("Steps taken: "+steps);
        
        
    }
}