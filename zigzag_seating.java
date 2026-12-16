
import java.util.*;
class zigzag_seating{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int num=1;
        int evencount=0;
        int[] totals=new int[n];

        for(int i=1;i<=n;i++){
            int sum=0;
            if(i%2==1){//odd print
                for(int j=1;j<=i;j++){
                    System.out.print(num+" ");
                    sum+=num;
                    num++;
                }
            }else{
                int start=num;
                for(int j=1;j<=i;j++){
                    sum+=num;//row total
                    num++;//move number 
                }
                for(int j=num - 1;j>=start;j--){
                    System.out.print(j+" ");
                }
            }
            totals[i - 1]=sum;
            if(sum%2==0){//even 
                evencount++;
            }
            System.out.println();
        }
        System.out.print("Row totals: ");
        for(int i=0;i<n;i++){
            System.out.print(totals[i]+" ");
        }
        System.out.println();
        System.out.println("Rows with even total: "+evencount);
    }
}