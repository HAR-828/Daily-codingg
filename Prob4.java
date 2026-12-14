import java.util.*;
class Prob4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=8;
        int target = 3;
        int arr[]= {1,3,-1,-3,5,3,6,7};
        
        for(int i=0;i<n-target + 1;i++){
            for(int j=i;j<i+target;j++){
                System.out.print(arr[j] + " ");
                
            }
            System.out.println(); 
        }
    }
}
//sliding window 