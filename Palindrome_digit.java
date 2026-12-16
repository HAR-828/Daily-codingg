import java.util.*;
class Palindrome_digit{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        long num=Math.abs(sc.nextLong());
        char choice = sc.next().charAt(0);
        if(choice=='A'||choice=='a'){
            long ld=num%10;
            long fd=num;
            while(fd>=10){
                fd/=10;
            }
            System.out.println("Sum of first and last digit: "+ (fd + ld));
        }
        else if(choice == 'B' || choice =='b'){
            long original = num,reverse=0;
            while(num>0){
                reverse=reverse*10 + (num % 10);
                num/=10;
            }
            if(original==reverse){
                System.out.println("Palindrome");
            }
            else{
                System.out.println("Not palindrome");
            }
        }
        else if(choice == 'C' || choice=='c'){
            int count=(num==0)? 1:0;
            while(num>0){
                count++;
                num/=10;
            }
            System.out.println("NUmber of Digits: "+ count);
        }
        else if(choice=='D'||choice=='d'){
            String s=String.valueOf(num);
            String[] words = {"zero","one","two","three","four","five","six","seven","eight","nine"};
            for(int i=0;i<s.length();i++){
                int digit=Character.getNumericValue(s.charAt(i));
                System.out.print(words[digit] + " ");
            }
        }
    }
}