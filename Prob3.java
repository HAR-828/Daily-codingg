public class Prob3 {
    public static void printSubarrays(int[] arr) {
        int n = arr.length;
        int max=0;
        int sum=0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum+=arr[k];
                }
                System.out.print(" -> " + sum);
                System.out.println();
                System.out.println(Math.max(max,sum));
            }
        }
    }

    public static void main(String[] args) {
        printSubarrays(new int[]{1, 2, 3});
    }
}


