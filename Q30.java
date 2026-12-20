
import java.util.Scanner;

public class Q30 {

    public static int[] sortedSquares(int[] nums) {

        int n = nums.length;
        int[] res = new int[n];

        int left = 0;
        int right = n - 1;
        int pos = n - 1;

        while (left <= right) {

            int leftSq = nums[left] * nums[left];
            int rightSq = nums[right] * nums[right];

            if (leftSq > rightSq) {
                res[pos] = leftSq;
                left++;
            } 
            else {
                res[pos] = rightSq;
                right--;
            }

            pos--;
        }

        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter " + n + " sorted array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int[] result = sortedSquares(nums);

        System.out.println("Sorted Squares:");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}
