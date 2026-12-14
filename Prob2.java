import java.util.*;
class Solution{
    public int minWindowSubarray(int[] arr , int[] target){
        int count=0;
        
        for(int i=0;i<target.length;i++){
            for(int j=0;j<arr.length;j++){
                if(target[i] == arr[j]){
                    count++;
                    break;
                }
            }
        }
        return (target.length == count)? count: 0;
    }
}
public class Prob2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++) arr[i] = scanner.nextInt();
        int m = scanner.nextInt();
        int[] target = new int[m];
        for (int i = 0; i < m; i++) target[i] = scanner.nextInt();
        Solution sol = new Solution();
        System.out.println(sol.minWindowSubarray(arr, target));
        scanner.close();
}
}
