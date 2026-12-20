
import java.util.Scanner;

public class Q27 {

    public static boolean hasBookPair(int[] prices, int budget) {

        int left = 0;
        int right = prices.length - 1;

        while (left < right) {

            int currentSum = prices[left] + prices[right];

            if (currentSum == budget) {
                return true;
            } 
            else if (currentSum < budget) {
                left++;
            } 
            else {
                right--;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of books:");
        int n = sc.nextInt();

        int[] prices = new int[n];

        System.out.println("Enter " + n + " sorted book prices:");

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        System.out.println("Enter the budget:");
        int budget = sc.nextInt();

        boolean result = hasBookPair(prices, budget);

        System.out.println("Result: " + result);

        sc.close();
    }
}
